package com.university.microservices.productos_service.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class InventoryEventProducer {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendInventoryUpdate(String eventMessage) {
        kafkaTemplate.send("inventory_update_events", eventMessage);
    }
}
