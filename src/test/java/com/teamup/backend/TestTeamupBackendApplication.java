package com.teamup.backend;

import org.springframework.boot.SpringApplication;

public class TestTeamupBackendApplication {

    public static void main(String[] args) {
        SpringApplication.from(TeamupBackendApplication::main)
                .with(TestcontainersConfiguration.class)
                .run(args);
    }
}
