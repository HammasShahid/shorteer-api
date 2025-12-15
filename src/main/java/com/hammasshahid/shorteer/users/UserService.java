package com.hammasshahid.shorteer.users;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var userInDb = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Invalid Credentials"));

        return new User(userInDb.getEmail(), userInDb.getPassword(), Collections.emptyList());
    }
}
