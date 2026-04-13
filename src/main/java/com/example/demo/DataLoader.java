package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

	@Bean
	CommandLineRunner initDatabase(ProductRepository repository) {
		return args -> {

			repository.save(new Product("Item1", 100.0, 10));
			repository.save(new Product("Item2", 300.0, 5));
			repository.save(new Product("Item3", 200.0, 8));
			repository.save(new Product("Item4", 500.0, 2));
			repository.save(new Product("Item5", 150.0, 12));

			System.out.println("Sample data inserted!");
		};
	}
}