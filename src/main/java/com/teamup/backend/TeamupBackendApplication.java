package com.teamup.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.teamup.backend.application.auth.AuthService;
import com.teamup.backend.application.auth.PasswordEncoder;
import com.teamup.backend.application.auth.TokenProvider;
import com.teamup.backend.application.avatar.AvatarStorage;
import com.teamup.backend.application.comment.CommentService;
import com.teamup.backend.application.event.EventService;
import com.teamup.backend.application.facility.FacilityService;
import com.teamup.backend.application.messaging.MessagePublisher;
import com.teamup.backend.application.user.UserService;
import com.teamup.backend.domain.repository.CommentRepository;
import com.teamup.backend.domain.repository.EventRepository;
import com.teamup.backend.domain.repository.FacilityRepository;
import com.teamup.backend.domain.repository.UserRepository;

@SpringBootApplication
public class TeamupBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(TeamupBackendApplication.class, args);
    }

    @Bean
    EventService eventService(
            EventRepository eventRepository,
            FacilityRepository facilityRepository,
            UserRepository userRepository,
            MessagePublisher messagePublisher) {

        return new EventService(eventRepository, facilityRepository, userRepository, messagePublisher);
    }

    @Bean
    UserService userService(
            UserRepository userRepository, EventRepository eventRepository, AvatarStorage avatarStorage) {
        return new UserService(userRepository, eventRepository, avatarStorage);
    }

    @Bean
    FacilityService facilityService(FacilityRepository facilityRepository) {
        return new FacilityService(facilityRepository);
    }

    @Bean
    CommentService commentService(
            CommentRepository commentRepository, EventRepository eventRepository, MessagePublisher messagePublisher) {
        return new CommentService(commentRepository, eventRepository, messagePublisher);
    }

    @Bean
    AuthService authService(
            UserRepository userRepository, PasswordEncoder passwordEncoder, TokenProvider tokenProvider) {
        return new AuthService(userRepository, passwordEncoder, tokenProvider);
    }
}
