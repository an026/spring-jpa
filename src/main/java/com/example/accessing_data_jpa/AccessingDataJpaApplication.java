package com.example.accessing_data_jpa;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AccessingDataJpaApplication {

	private static final Logger logger = LoggerFactory.getLogger(AccessingDataJpaApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(AccessingDataJpaApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(CustomerRepository customerRepository) {
		return (args) -> {
			// save a few customers
			customerRepository.save(new Customer("Jack", "Bauer"));
			customerRepository.save(new Customer("Chloe","O'Brian"));
			customerRepository.save(new Customer("Kim","Bauer"));
			customerRepository.save(new Customer("David","Palmer"));
			customerRepository.save(new Customer("Michelle","Dessler"));

			// fetch all customers
			logger.info("Customers found with findAll():");
			logger.info("-------------------------------");
			customerRepository.findAll().forEach(customer -> {
				logger.info(customer.toString());
			});
			logger.info("");

			// fetch an individual customer by ID
			Customer customer = customerRepository.findById(1L);
			logger.info("Customer found with findById(1L):");
			logger.info("-------------------------------");
			logger.info(customer.toString());
			logger.info("");

			// fetch customers by lastname
			logger.info("Customer found with findByLastName('Bauer'):");
			logger.info("--------------------------------------------");
			customerRepository.findByLastName("Bauer").forEach(bauer -> {
                logger.info(bauer.toString());
            });
			logger.info("");
		};
	}
}
