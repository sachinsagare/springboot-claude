package com.example.demo.controller;

import com.example.demo.dto.GreetingResponse;
import com.example.demo.service.GreetingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

  private final GreetingService greetingService;

  public GreetingController(GreetingService greetingService) {
    this.greetingService = greetingService;
  }

  @GetMapping("/api/greeting")
  public ResponseEntity<GreetingResponse> greet(
      @RequestParam(required = false) String name) {
    return ResponseEntity.ok(greetingService.greet(name));
  }
}
