package com.project.APIGateway.service;

import com.project.APIGateway.model.dto.UserRequest;
import reactor.core.publisher.Mono;

public interface GatewayService {
    Mono<Boolean> sendUserRequest(UserRequest userRequest);
    Mono<Boolean> sendUserSessions(UserRequest userRequest);
}
