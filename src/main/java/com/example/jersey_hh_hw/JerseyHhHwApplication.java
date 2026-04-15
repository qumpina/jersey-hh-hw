package com.example.jersey_hh_hw;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class JerseyHhHwApplication {

	public static void main(String[] args) {
		SpringApplication.run(JerseyHhHwApplication.class, args);
	}

}
