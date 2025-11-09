package com.prescription;

import com.prescription.model.User;
import com.prescription.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PrescriptionApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrescriptionApplication.class, args);
	}

    // seed a user into H2 for login (username: user / password: pass)
    @Bean
    CommandLineRunner seed(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                User u = new User();
                u.setUsername("user");
                // password stored plain for simplicity; Security uses a no-op encoder below
                u.setPassword("{noop}pass");
                u.setFullName("Default User");
                userRepository.save(u);
            }
        };
    }

}
