package com.leaderapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class HealthController {
    @GetMapping("/api/health")
    public String health(){
        log.debug("Health check requested");
        return "OK";
    }
}
