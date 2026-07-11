package com.johnblando.quickstart;

import com.johnblando.quickstart.services.ColorPrinter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrinterController {
  private ColorPrinter colorPrinter;

  public PrinterController(ColorPrinter colorPrinter) {
    this.colorPrinter = colorPrinter;
  }

  @GetMapping(path = "/colors")
  public String greetColors() {
    return colorPrinter.print();
  }
}
