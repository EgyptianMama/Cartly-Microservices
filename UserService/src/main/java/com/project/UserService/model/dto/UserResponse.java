package com.project.UserService.model.dto;

import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class UserResponse { private String message; private String userName; private String userEmail; }
