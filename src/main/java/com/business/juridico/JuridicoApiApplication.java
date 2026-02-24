package com.business.juridico;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class JuridicoApiApplication {
	public static void main(String[] args) {
		SpringApplication.run(JuridicoApiApplication.class, args);
	}

}
