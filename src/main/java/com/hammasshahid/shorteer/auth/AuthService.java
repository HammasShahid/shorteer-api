package com.hammasshahid.shorteer.auth;

import com.hammasshahid.shorteer.users.*;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final JwtConfig jwtConfig;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        Long id = (Long) authentication.getPrincipal();
        return userRepository.findById(id).orElse(null);
    }

    public Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return (Long) authentication.getPrincipal();
    }

    public boolean isAdminLoggedIn() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getAuthorities()
                .stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_" + Role.ADMIN.name()));
    }

    public UserDto registerUser(RegisterRequest request) {

        boolean emailExists = userRepository.existsByEmail(request.getEmail());
        boolean usernameExists = userRepository.existsByUsername(request.getUsername());
        if (emailExists) {
            throw new UserAlreadyExistsException("User with that email already exists");
        }
        if (usernameExists) {
            throw new UserAlreadyExistsException("User with that username already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail().trim());
        user.setUsername(request.getUsername().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        if (request.getRole() != null)
            user.setRole(Role.valueOf(request.getRole()));
        else
            user.setRole(Role.USER);

        userRepository.save(user);
        return userMapper.toDto(user);
    }

    public JwtResponse authenticate(String email, String password, HttpServletResponse response) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(email, password);
        authenticationManager.authenticate(authentication);
        User user = userRepository.findByEmail(email).orElseThrow();

        String refreshToken = jwtService.generateRefreshToken(user).toString();
        String accessToken = jwtService.generateAccessToken(user).toString();

        ResponseCookie responseCookie =  ResponseCookie.from("refreshToken", refreshToken)
                .path("/auth/refresh")
                .secure(true)
                .httpOnly(true)
                .maxAge(jwtConfig.getRefreshTokenExpirationSeconds())
                .sameSite("None")
                .build();
        response.addHeader(HttpHeaders.SET_COOKIE, responseCookie.toString());

        return new JwtResponse(accessToken);
    }

    public void clearRefreshCookie(HttpServletResponse response) {
        ResponseCookie responseCookie = ResponseCookie.from("refreshToken", "")
                .path("/auth/refresh")
                .httpOnly(true)
                .secure(true)
                .maxAge(0)
                .sameSite("None")
                .build();

        response.setHeader(HttpHeaders.SET_COOKIE, responseCookie.toString());
    }

    public UserDto getUserMeResponse() {
        User user = getCurrentUser();
        return new UserDto(user.getId(), user.getEmail(), user.getUsername());
    }
}
