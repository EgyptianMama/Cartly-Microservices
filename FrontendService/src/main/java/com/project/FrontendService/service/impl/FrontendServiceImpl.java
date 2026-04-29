package com.project.FrontendService.service.impl;

import com.project.FrontendService.service.FrontendService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Log4j2
@RequiredArgsConstructor
public class FrontendServiceImpl implements FrontendService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Override
    public void sendUserInteraction(String userInteraction) {
        log.info("Sending user interaction: {}", userInteraction);
        this.kafkaTemplate.send("User-Journey", userInteraction);
    }
}
