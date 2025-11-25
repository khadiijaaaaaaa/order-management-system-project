package com.exemple.orderservice.config;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;

@Configuration
public class RabbitMQConfig {

    // Crée l'échange (le "hub" central)
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange("order.exchange"); // [cite: 175]
    }

    // Crée la file d'attente (la "boîte aux lettres" spécifique)
    @Bean
    public Queue queue() {
        return new Queue("order.queue", false); // [cite: 185]
    }

    // Lie l'échange à la file d'attente en utilisant une "routing key"
    @Bean
    public Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue)
                .to(exchange)
                .with("order.created"); //
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
