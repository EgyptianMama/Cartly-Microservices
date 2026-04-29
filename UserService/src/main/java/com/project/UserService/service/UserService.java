package com.project.UserService.service;

import com.project.UserService.model.dto.UserRequest;
import com.project.UserService.model.dto.UserResponse;
import java.io.IOException;
import java.util.List;

public interface UserService {
    UserResponse addUser(UserRequest userRequest);
    UserResponse addSession(UserRequest userRequest);
    UserResponse showLatestSession();
    byte[] generatePdf() throws IOException;
    List<String> getJourneyPath();
}
