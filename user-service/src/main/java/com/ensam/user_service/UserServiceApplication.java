package com.ensam.user_service;

import com.ensam.user_service.model.User;
import com.ensam.user_service.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
	}
    @Bean
    CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            User user1 = new User(null,"Oumaima", "Belabbas");
            userRepository.save(user1);
            User user2 = new User(null, "Ali", "Salma");
            userRepository.save(user2);
        };
    }

}
