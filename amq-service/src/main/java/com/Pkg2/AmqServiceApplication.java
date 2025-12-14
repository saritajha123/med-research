package com.Pkg2;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAutoConfiguration
@EnableRabbit
public class AmqServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AmqServiceApplication.class, args);
	}

}
