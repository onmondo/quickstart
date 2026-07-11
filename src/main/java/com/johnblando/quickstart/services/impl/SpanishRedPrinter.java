package com.johnblando.quickstart.services.impl;

import com.johnblando.quickstart.services.RedPrinter;
import org.springframework.stereotype.Component;

//@Component
public class SpanishRedPrinter implements RedPrinter {
  @Override
  public String print() {
    return "rojo";
  }
}
