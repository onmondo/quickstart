package com.johnblando.quickstart;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingsController {
  @GetMapping(path = "/live")
  public String greet() {
    return "Hello";
  }

  }
