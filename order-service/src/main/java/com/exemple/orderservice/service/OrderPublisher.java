package com.exemple.orderservice.service;

import com.exemple.orderservice.model.Order;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OrderPublisher {

    private final RabbitTemplate rabbitTemplate; // L'outil pour envoyer des messages

    @Value("${rabbitmq.exchange}")
    private String exchange;

    @Value("${rabbitmq.routingkey}")
    private String routingKey;

    // Injection de RabbitTemplate
    public OrderPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    // Méthode pour envoyer la commande
    public void sendOrder(Order order) {
        // Convertit l'objet Order en JSON et l'envoie
        rabbitTemplate.convertAndSend(exchange, routingKey, order);
        System.out.println("Order sent to queue: " + order.getId());
    }
}
