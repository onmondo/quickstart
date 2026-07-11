package com.johnblando.quickstart;

import com.johnblando.quickstart.config.PizzaConfig;
import com.johnblando.quickstart.services.ColorPrinter;
import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

/** Class 1.1 -
 * @SptringBootApplication it is an alias of different number of annotations:
 * @Configuration - Identifies a configuration class (Bean)
 * @ComponentScan - Looks for Beans and Beans that are needed
 * @EnableAutoConfiguration - Provides sensible defaults
 */

@SpringBootApplication
@Log
public class QuickstartApplication implements CommandLineRunner {

	private ColorPrinter colorPrinter;
	private PizzaConfig pizzaConfig;
	private DataSource dataSource;
	public QuickstartApplication(final DataSource dataSource, ColorPrinter colorPrinter, PizzaConfig pizzaConfig) {
		this.dataSource = dataSource;
		this.colorPrinter = colorPrinter;
		this.pizzaConfig = pizzaConfig;
	}
	public static void main(String[] args) {
		SpringApplication.run(QuickstartApplication.class, args);
	}

	@Override
	public void run(final String... args) {
		System.out.println(colorPrinter.print());

		System.out.println(String.format("I want %s crust pizza, with %s and %s sauce", pizzaConfig.getCrust(), pizzaConfig.getTopping(), pizzaConfig.getSauce()));

//		log.info("Datasource: " + dataSource.toString());
//		final JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
//		restTemplate.execute("select 1");

		// First pattern to connect to a Database is DAO (Data Access Object) Pattern
//		var connection = DriverManager.getConnection(JDBC_URL);
//		var statement = connection.createStatement();
//		var createTableStatement = "CREATE TABLE TASKS (id SERIAL PRIMARY KEY, name VARCHAR(255))";
//		statement.execute(createTableStatement);
//
//		System.out.println("Table created!");
	}
}
