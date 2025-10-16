package com.example.asyncapitest.messaging;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    @KafkaListener(topics = "orders", groupId = "demo-consumer", containerFactory = "kafkaListenerContainerFactory")
    public void onOrderCreated(@Payload OrderCreated event, ConsumerRecord<String, OrderCreated> record) {
        System.out.printf("Consumed OrderCreated(key=%s, partition=%d, offset=%d): %s%n",
                record.key(), record.partition(), record.offset(), event.getOrderId());
        // your business logic here
    }
}

