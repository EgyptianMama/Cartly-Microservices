package com.project.FrontendService.controller;

import com.project.FrontendService.service.FrontendService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class KafkaController {

    private final FrontendService frontendService;

    @PostMapping("/journey")
    public void capture(@RequestBody String userInteraction) {
        frontendService.sendUserInteraction(userInteraction);
    }
}
