package com.project.APIGateway.service.impl;

import com.project.APIGateway.model.dto.UserRequest;
import com.project.APIGateway.service.GatewayService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@Log4j2
public class GatewayServiceImpl implements GatewayService {

    private final WebClient webClient;

    public GatewayServiceImpl(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8083/users").build();
    }

    @Override
    public Mono<Boolean> sendUserRequest(UserRequest userRequest) {
        return webClient.post().uri("/add").bodyValue(userRequest)
                .exchangeToMono(response -> {
                    if (response.statusCode().is2xxSuccessful()) { log.info("USER SENT!"); return Mono.just(true); }
                    else { log.warn("Failed to send user!"); return Mono.just(false); }
                });
    }

    @Override
    public Mono<Boolean> sendUserSessions(UserRequest userRequest) {
        return webClient.post().uri("/addSession").bodyValue(userRequest)
                .exchangeToMono(response -> {
                    if (response.statusCode().is2xxSuccessful()) { log.info("SESSION SENT!"); return Mono.just(true); }
                    else { log.warn("Failed to send session!"); return Mono.just(false); }
                });
    }
}
