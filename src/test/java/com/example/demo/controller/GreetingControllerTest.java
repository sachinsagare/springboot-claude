package com.example.demo.controller;

import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.demo.dto.GreetingResponse;
import com.example.demo.service.GreetingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(GreetingController.class)
class GreetingControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockBean private GreetingService greetingService;

  @Test
  void returnsGreetingForGivenName() throws Exception {
    when(greetingService.greet("Ada")).thenReturn(new GreetingResponse("Hello, Ada!"));

    mockMvc
        .perform(get("/api/greeting").param("name", "Ada"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.message", is("Hello, Ada!")));
  }
}
