package com.iplarena.api.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

  private static final Logger logger = LoggerFactory.getLogger(HealthController.class);

  @GetMapping("/api/health")
  public String health() {
    logger.info("Health endpoint accessed");

    return "IPL Arena Backend is running!";
  }
}
