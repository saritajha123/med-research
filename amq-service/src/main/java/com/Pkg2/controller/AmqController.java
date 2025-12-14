package com.Pkg2.controller;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
public class AmqController {
	
	 @Autowired
     private RabbitTemplate rabbitTemplate;
	 
	 @Autowired
	 private ObjectMapper objectMapper;
	
	
	
	@PostMapping("/amq")
	public void post(@RequestBody Participant event) {
		System.out.println("Request Received with event: " + event);
		if(event != null) {
			
			 try {
				rabbitTemplate.convertAndSend("participant-queue", objectMapper.writeValueAsString(event));
			} catch (JsonProcessingException | AmqpException e) {
				e.printStackTrace();
			}
			
		}
	}

}
