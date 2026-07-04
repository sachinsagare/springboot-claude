package com.example.demo.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.demo.dto.GreetingResponse;
import org.junit.jupiter.api.Test;

class GreetingServiceTest {

  private final GreetingService service = new GreetingService();

  @Test
  void greetsGivenName() {
    GreetingResponse response = service.greet("Grace");
    assertThat(response.message()).isEqualTo("Hello, Grace!");
  }

  @Test
  void greetsWorldWhenNameBlank() {
    GreetingResponse response = service.greet(" ");
    assertThat(response.message()).isEqualTo("Hello, world!");
  }
}
