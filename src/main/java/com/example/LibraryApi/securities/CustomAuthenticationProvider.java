package com.example.LibraryApi.securities;

import com.example.LibraryApi.models.User;
import com.example.LibraryApi.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationProvider implements AuthenticationProvider {

    private final UserService userService;
    private final PasswordEncoder encoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String username = authentication.getName();
        String password = authentication.getCredentials().toString();

        Optional<User> optionalUser = userService.findByUsername(username);
        if (optionalUser.isEmpty())
            throw new UsernameNotFoundException("User and/or password invalid.");

        User user = optionalUser.get();
        boolean isValidPassword = encoder.matches(password, user.getPassword());

        if (isValidPassword)
            return new CustomAuthentication(user);

        throw new UsernameNotFoundException("User and/or password invalid.");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.isAssignableFrom(UsernamePasswordAuthenticationToken.class);
    }
}
