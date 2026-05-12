package com.johnblando.quickstart.services.impl;

import com.johnblando.quickstart.services.BluePrinter;
import com.johnblando.quickstart.services.ColorPrinter;
import com.johnblando.quickstart.services.GreenPrinter;
import com.johnblando.quickstart.services.RedPrinter;
//import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class ColorPrinterImpl implements ColorPrinter {
  private RedPrinter redPrinter;
  private BluePrinter bluePrinter;
  private GreenPrinter greenPrinter;

  public ColorPrinterImpl(RedPrinter redPrinter, BluePrinter bluePrinter, GreenPrinter greenPrinter) {
    // Old way to instantiate concrete classes without using Bean
//    this.redPrinter = new EnglishRedPrinter();
//    this.bluePrinter = new EnglishBluePrinter();
//    this.greenPrinter = new EnglishGreenPrinter();
    this.redPrinter = redPrinter;
    this.bluePrinter = bluePrinter;
    this.greenPrinter = greenPrinter;
  }

  @Override
  public String print() { return String.join(redPrinter.print(), bluePrinter.print(), greenPrinter.print() ); }
}
