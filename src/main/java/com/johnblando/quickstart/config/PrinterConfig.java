package com.johnblando.quickstart.config;

import com.johnblando.quickstart.services.*;
import com.johnblando.quickstart.services.impl.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Class 1.0 - one way to create Bean class using configuration
@Configuration
public class PrinterConfig {

  @Bean
  public BluePrinter bluePrinter() {
    return new SpanishBluePrinter();
  }

  @Bean
  public RedPrinter redPrinter() {
    return new SpanishRedPrinter();
  }

//  @Bean
//  public GreenPrinter greenPrinter() {
//    return new SpanishGreenPrinter();
//  }

//  @Bean
//  public ColorPrinter colorPrinter(BluePrinter bluePrinter, RedPrinter redPrinter, GreenPrinter greenPrinter) {
//    return new ColorPrinterImpl(redPrinter, bluePrinter, greenPrinter);
//  }
}
