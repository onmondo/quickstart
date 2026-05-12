package com.johnblando.quickstart;

import com.johnblando.quickstart.services.ColorPrinter;
import com.johnblando.quickstart.services.impl.ColorPrinterImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Class 1.1 -
 * @SptringBootApplication it is an alias of different number of annotations:
 * @Configuration - Identifies a configuration class (Bean)
 * @ComponentScan - Looks for Beans and Beans that are needed
 * @EnableAutoConfiguration - Provides sensible defaults
 */

@SpringBootApplication
public class QuickstartApplication implements CommandLineRunner {

	private ColorPrinter colorPrinter;

	public QuickstartApplication(ColorPrinter colorPrinter) {
		this.colorPrinter = colorPrinter;
	}
	public static void main(String[] args) {
		SpringApplication.run(QuickstartApplication.class, args);
	}

	@Override
	public void run(final String... args) {
//		final ColorPrinter colorPrinter = new ColorPrinterImpl(); -> without using Bean
		System.out.println(colorPrinter.print());
	}
}
