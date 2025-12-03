package com.trucdnd.volunteerhub.auth;

import com.trucdnd.volunteerhub.auth.dto.AuthResponse;
import com.trucdnd.volunteerhub.auth.dto.LoginRequest;
import com.trucdnd.volunteerhub.auth.dto.RegisterRequest;
import com.trucdnd.volunteerhub.security.JwtTokenProvider;
import com.trucdnd.volunteerhub.user.UserRepository;
import com.trucdnd.volunteerhub.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );
        String token = jwtTokenProvider.generateToken(authentication);
        return new AuthResponse(token);
    }

    public void register(RegisterRequest request) {
        User newUser = User.builder()
                .fullName(request.fullName())
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .phoneNumber(request.phoneNumber())
                .isAdmin(false)
                .status(User.Status.active)
                .build();
        userRepository.save(newUser);
    }
}
