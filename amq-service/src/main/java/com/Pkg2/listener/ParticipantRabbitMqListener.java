package com.Pkg2.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ParticipantRabbitMqListener {

    @RabbitListener(queues = "participant-queue")
    public void receiveMessage(String message) {
        System.out.println("Received message in rabbit mq listener: " + message);
    }
}