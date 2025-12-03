package com.trucdnd.volunteerhub.user.dto;

import com.trucdnd.volunteerhub.user.model.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@Builder
public class UserDto {
    private Integer id;
    private String email;
    private String fullName;
    private String phoneNumber;
    private Boolean isAdmin;
    private User.Status status;
}
