package com.tsola2002.intro_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroAppApplication {

	public static void main(String[] args) {

		SpringApplication.run(IntroAppApplication.class, args);
		System.out.println("Welcome to omatsola's spring application");
	}

}
