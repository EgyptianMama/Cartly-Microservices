package com.project.UserService.model.dto;

import lombok.*; import jakarta.validation.constraints.Email; import jakarta.validation.constraints.NotBlank;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class UserRequest {
    @NotBlank(message = "User name is required") private String userName;
    @NotBlank(message = "Email is required") @Email(message = "Invalid email") private String userEmail;
}
