package com.johnblando.quickstart.services.impl;

import com.johnblando.quickstart.services.BluePrinter;
import org.springframework.stereotype.Component;

//@Component
public class SpanishBluePrinter implements BluePrinter {
  @Override
  public String print() {
    return "azul";
  }
}
