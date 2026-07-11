package com.johnblando.quickstart.services.impl;

import com.johnblando.quickstart.services.GreenPrinter;
import org.springframework.stereotype.Component;

//@Component
public class SpanishGreenPrinter implements GreenPrinter {
  @Override
  public String print() {
    return "verde";
  }
}
