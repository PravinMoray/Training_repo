package com.esci.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@EnableWebMvc
@ComponentScan("com.esci.*")
@EnableAutoConfiguration
@SpringBootApplication
public class DemoRestSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoRestSpringApplication.class, args);
	}

}
