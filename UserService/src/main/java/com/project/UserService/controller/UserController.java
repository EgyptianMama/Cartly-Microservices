package com.project.UserService.controller;

import com.project.UserService.model.dto.UserRequest;
import com.project.UserService.model.dto.UserResponse;
import com.project.UserService.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/add")
    public ResponseEntity<UserResponse> add(@Valid @RequestBody UserRequest userRequest) {
        return new ResponseEntity<>(userService.addUser(userRequest), HttpStatus.OK);
    }

    @PostMapping("/addSession")
    public ResponseEntity<UserResponse> addSession(@Valid @RequestBody UserRequest userRequest) {
        return new ResponseEntity<>(userService.addSession(userRequest), HttpStatus.OK);
    }

    @GetMapping("/show")
    public ResponseEntity<UserResponse> show() {
        return new ResponseEntity<>(userService.showLatestSession(), HttpStatus.OK);
    }

    @GetMapping("/showPath")
    public ResponseEntity<List<String>> showJourney() {
        return new ResponseEntity<>(userService.getJourneyPath(), HttpStatus.OK);
    }

    @GetMapping("/generatePdf")
    public ResponseEntity<byte[]> generatePdf() {
        try {
            byte[] pdfContent = userService.generatePdf();
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=myJourney.pdf");
            headers.setContentType(MediaType.APPLICATION_PDF);
            return new ResponseEntity<>(pdfContent, headers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
