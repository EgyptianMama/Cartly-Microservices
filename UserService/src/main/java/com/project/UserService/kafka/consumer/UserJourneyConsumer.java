package com.project.UserService.kafka.consumer;

import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
@Log4j2
@Getter
public class UserJourneyConsumer {

    private final List<String> messageWindow = new ArrayList<>();
    private boolean sessionActive = false;
    private boolean sessionStarted = false;
    private boolean endSession = false;

    @KafkaListener(topics = "User-Journey", groupId = "group-02")
    public void receiveUserInteraction(String value) {
        if (!sessionActive) {
            if ("Start Session".equals(value)) {
                sessionActive = true;
                sessionStarted = false;
                endSession = false;
                messageWindow.clear();
                log.info("Session started.");
            }
        } else {
            if ("End Session".equals(value)) {
                endSession = true;
            } else if ("Yes Button".equals(value) && endSession) {
                sessionActive = false;
                sessionStarted = false;
                endSession = false;
                log.info("Session ended.");
            } else if ("Yes Button".equals(value) && !sessionStarted) {
                sessionStarted = true;
                log.info("Session confirmed.");
            } else {
                messageWindow.add(value);
                log.info("Added message to messageWindow: {}", value);
            }
        }
    }
}
