package com.iplarena.api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HealthControllerTest {

  private final HealthController healthController = new HealthController();

  @Test
  void healthShouldReturnExpectedMessage() {

    String response = healthController.health();

    assertEquals("IPL Arena Backend is running!", response);
  }
}
