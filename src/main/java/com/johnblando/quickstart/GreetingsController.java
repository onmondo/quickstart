package com.johnblando.quickstart;

import com.johnblando.quickstart.services.ColorPrinter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingsController {

  private ColorPrinter colorPrinter;

  public GreetingsController(ColorPrinter colorPrinter) {
    this.colorPrinter = colorPrinter;
  }
  @GetMapping(path = "/live")
  public String greet() {
    return "Hello";
  }


  @GetMapping(path = "/colors")
  public String greetColors() {
    return colorPrinter.print();
  }
}
