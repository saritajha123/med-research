package com.research;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@EnableAutoConfiguration
@ImportResource("classpath:integration-config.xml")
public class MedResearchProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(MedResearchProjectApplication.class, args);
	}

}
