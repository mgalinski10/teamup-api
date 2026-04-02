package com.teamup.backend.api.request;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/cities")
public class CityController {
    @GetMapping
    public ResponseEntity<Page<String>> getAllCities() {
        return ResponseEntity.ok().body(new PageImpl<>(List.of("RUMIA", "GDYNIA", "GDAŃSK", "WARZENKO")));
    }
}
