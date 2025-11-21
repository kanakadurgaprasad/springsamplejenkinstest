package com.example.jenkinstest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JenkinstestApplication {

	public static void main(String[] args) {
		System.out.print("Hellow World");
		SpringApplication.run(JenkinstestApplication.class, args);
	}

}
