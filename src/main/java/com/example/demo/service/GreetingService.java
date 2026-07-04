package com.example.demo.service;

import com.example.demo.dto.GreetingResponse;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

  public GreetingResponse greet(String name) {
    String who = (name == null || name.isBlank()) ? "world" : name;
    return new GreetingResponse("Hello, " + who + "!");
  }
}
