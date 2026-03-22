package com.example.project.controller;

import com.example.project.service.GithubService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AccessController {

    private final GithubService service;

    public AccessController(GithubService service) {
        this.service = service;
    }

    @GetMapping("/access-report")
    public Mono<Map<String, List<String>>> getReport(
            @RequestParam String org) {

        return service.getAccessReport(org);
    }
}