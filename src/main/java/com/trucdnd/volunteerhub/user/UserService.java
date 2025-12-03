package com.trucdnd.volunteerhub.user;

import com.trucdnd.volunteerhub.user.dto.CreateUserRequest;
import com.trucdnd.volunteerhub.user.dto.UpdateUserRequest;
import com.trucdnd.volunteerhub.user.dto.UserDto;
import com.trucdnd.volunteerhub.user.model.User;
import lombok.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@Getter @Setter
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    public UserDto getById(Integer id) {
        return userRepository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new RuntimeException("User not found!"));
    }

    public UserDto update(Integer id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!"));
        user.setFullName(request.fullName());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        return mapToDto(user);
    }

    public UserDto register(CreateUserRequest req) {
        User newUser = User.builder()
                .fullName(req.fullName())
                .email(req.fullName())
                .phoneNumber(req.phoneNumber())
                .passwordHash(passwordEncoder.encode(req.password()))
                .isAdmin(false)
                .status(User.Status.active)
                .build();

        return mapToDto(userRepository.save(newUser));
    }

    private UserDto mapToDto(User user) {
        return UserDto.builder().id(user.getId())
                .email(user.getEmail())
                .status(user.getStatus())
                .fullName(user.getFullName())
                .isAdmin(user.getIsAdmin())
                .phoneNumber(user.getPhoneNumber())
                .build();
    }

    public User getCurrentUser() {
        return userRepository.findByEmail(
                Objects.requireNonNull(SecurityContextHolder.getContext()
                        .getAuthentication()).getName()
        ).orElseThrow(() -> new RuntimeException("Current user not found!"));
    }

}
