package com.cibertec.clase3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class Clase3Application {

	public static void main(String[] args) {
		SpringApplication.run(Clase3Application.class, args);
	}

}
