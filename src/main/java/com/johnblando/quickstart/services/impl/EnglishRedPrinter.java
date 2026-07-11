package com.johnblando.quickstart.services.impl;

import com.johnblando.quickstart.services.RedPrinter;
import org.springframework.stereotype.Component;

@Component
public class EnglishRedPrinter implements RedPrinter {
  @Override
  public String print() { return "red"; }
}
