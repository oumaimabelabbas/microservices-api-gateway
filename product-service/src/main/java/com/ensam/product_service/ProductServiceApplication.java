package com.ensam.product_service;

import com.ensam.product_service.model.Product;
import com.ensam.product_service.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductServiceApplication.class, args);
	}

    @Bean
    CommandLineRunner init(ProductRepository productRepository) {
        return args -> {
            Product product1 = new Product(null,"laptop", 23233);
            productRepository.save(product1);
            Product product2 = new Product(null,"disque", 23233);
            productRepository.save(product2);
        };
    }

}
