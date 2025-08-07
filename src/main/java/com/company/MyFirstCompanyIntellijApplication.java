package com.company;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class MyFirstCompanyIntellijApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyFirstCompanyIntellijApplication.class, args);
		System.out.println("This project developed by Awadhut" + LocalDateTime.now());

	}
}
