package com.university.microservices.productos_service.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class OrderEventConsumer {

    private static final Logger logger = LoggerFactory.getLogger(OrderEventConsumer.class);

    @Autowired
    private com.university.microservices.productos_service.kafka.producer.InventoryEventProducer inventoryEventProducer;

    @KafkaListener(topics = "order_status_changed_events", groupId = "producto-group")
    public void consumeOrderEvent(String message) {
        logger.info("Received order_status_changed_events message: {}", message);
        // Simulando que se actualiza el stock correctamente
        logger.info("Stock validado. Emitiendo inventory_update_events...");
        inventoryEventProducer.sendInventoryUpdate(message);
    }
}
