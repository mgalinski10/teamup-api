package com.teamup.backend.api;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/sports")
public class SportsController {
    @GetMapping
    public ResponseEntity<Page<String>> getAllSports() {
        return ResponseEntity.ok()
                .body(new PageImpl<>(List.of("football", "basketball", "tennis", "running", "volleyball")));
    }
}
