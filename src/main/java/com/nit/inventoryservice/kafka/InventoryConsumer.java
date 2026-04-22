package com.nit.inventoryservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    @KafkaListener(topics = "order-topic", groupId = "order-group")
    public void consumer(OrderEvent event) {
        System.out.println("Received order: " + event.getProductId());
    }
}
