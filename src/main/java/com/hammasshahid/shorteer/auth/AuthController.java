package com.hammasshahid.shorteer.auth;

import com.hammasshahid.shorteer.common.ErrorDto;
import com.hammasshahid.shorteer.users.User;
import com.hammasshahid.shorteer.users.UserDto;
import com.hammasshahid.shorteer.users.UserRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthService authService;

    @GetMapping("/me")
    public UserDto me() {
        return authService.getUserMeResponse();
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@Validated @RequestBody RegisterRequest request, UriComponentsBuilder uriComponentsBuilder) {
        UserDto userDto = authService.registerUser(request);

        URI uri = uriComponentsBuilder.path("/users/{id}").buildAndExpand(userDto.getId()).toUri();
        return ResponseEntity
                .created(uri)
                .body(userDto);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Validated @RequestBody LoginRequest request, HttpServletResponse response) {
        JwtResponse jwtResponse = authService.authenticate(request.getEmail(), request.getPassword(), response);
        return ResponseEntity.ok(jwtResponse);
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtResponse> refresh(@CookieValue(name = "refreshToken", required = false) String refreshToken) {
        if (refreshToken == null)
            throw new UnauthorizedException();

        Jwt refreshJwt = jwtService.parseToken(refreshToken);

        if (refreshJwt == null || refreshJwt.isExpired()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        User user = userRepository.findById(refreshJwt.getUserId()).orElseThrow();

        Jwt accessToken = jwtService.generateAccessToken(user);
        return ResponseEntity.ok(new JwtResponse(accessToken.toString()));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletResponse response) {
        authService.clearRefreshCookie(response);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorDto> handleBadCredentialsException() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorDto("Email or password is incorrect."));
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErrorDto> handleUserAlreadyExistsException(UserAlreadyExistsException e) {
        String message = "User already exists";
        if (e.getMessage() != null) {
            message = e.getMessage();
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorDto(message));
    }
}
