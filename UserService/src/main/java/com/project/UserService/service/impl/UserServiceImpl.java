package com.project.UserService.service.impl;

import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.*;
import com.project.UserService.kafka.consumer.UserJourneyConsumer;
import com.project.UserService.model.dto.UserRequest;
import com.project.UserService.model.dto.UserResponse;
import com.project.UserService.model.entity.Session;
import com.project.UserService.model.entity.User;
import com.project.UserService.repository.SessionRepository;
import com.project.UserService.repository.UserRepository;
import com.project.UserService.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
@Log4j2
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserJourneyConsumer userJourneyConsumer;
    private final UserRepository userRepository;
    private final SessionRepository sessionRepository;

    @Override
    public UserResponse addUser(UserRequest userRequest) {
        log.info("Checking user: {}", userRequest.getUserName());
        if (userRepository.findByUserName(userRequest.getUserName()) == null) {
            User user = User.builder().userName(userRequest.getUserName()).userEmail(userRequest.getUserEmail()).build();
            userRepository.save(user);
            return UserResponse.builder().message("USER HAS BEEN ADDED.").userName(user.getUserName()).userEmail(user.getUserEmail()).build();
        }
        return UserResponse.builder().message("USER ALREADY EXISTS.").build();
    }

    @Override
    public UserResponse addSession(UserRequest userRequest) {
        Session session = Session.builder().userName(userRequest.getUserName()).userEmail(userRequest.getUserEmail()).build();
        sessionRepository.save(session);
        return UserResponse.builder().message("SESSION HAS BEEN ADDED.").userName(session.getUserName()).userEmail(session.getUserEmail()).build();
    }

    @Override
    public UserResponse showLatestSession() {
        Optional<Session> latestSession = sessionRepository.findFirstByOrderByUsersIdDesc();
        UserResponse response = new UserResponse();
        latestSession.ifPresent(session -> {
            response.setMessage("THIS IS THE LATEST SESSION");
            response.setUserName(session.getUserName());
            response.setUserEmail(session.getUserEmail());
        });
        return response;
    }

    @Override
    public List<String> getJourneyPath() {
        return userJourneyConsumer.getMessageWindow();
    }

    @Override
    public byte[] generatePdf() throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Rectangle pageSize = new Rectangle(PageSize.A4.getHeight(), PageSize.A4.getWidth());
        Document document = new Document(pageSize);
        PdfWriter.getInstance(document, outputStream);
        document.open();

        Font headingFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 36, new Color(84, 105, 212));
        Font subheadingFont = FontFactory.getFont(FontFactory.HELVETICA, 23, new Color(0, 0, 129));
        Font pathlistFont = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE, 20, new Color(54, 69, 79));
        Font endcontentFont = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE, 13, new Color(54, 69, 79));

        Paragraph heading = new Paragraph("Explore Your Journey In Our Cartly Website", headingFont);
        heading.setAlignment(Element.ALIGN_CENTER);
        Paragraph space = new Paragraph(" ");
        Paragraph subheading = new Paragraph("You traversed the following path:", subheadingFont);
        subheading.setAlignment(Element.ALIGN_CENTER);
        Paragraph pathlist = new Paragraph(String.valueOf(userJourneyConsumer.getMessageWindow()), pathlistFont);
        pathlist.setAlignment(Element.ALIGN_CENTER);
        Paragraph endcontent = new Paragraph("Thanks For Your Visit !!", endcontentFont);
        endcontent.setAlignment(Element.ALIGN_CENTER);

        document.add(heading); document.add(space); document.add(subheading);
        document.add(space); document.add(pathlist); document.add(space);
        document.add(endcontent);
        document.close();
        return outputStream.toByteArray();
    }
}
