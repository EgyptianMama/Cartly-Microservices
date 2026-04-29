package com.project.APIGateway.model.dto;

import lombok.*; 

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class UserRequest { private String userName; private String userEmail; }
