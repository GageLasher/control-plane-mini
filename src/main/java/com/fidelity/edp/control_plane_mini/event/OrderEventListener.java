package com.fidelity.edp.control_plane_mini.event;

import com.fidelity.edp.commerce.OrderCreated;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.header.Header;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class OrderEventListener {

    private static final Logger log = LoggerFactory.getLogger(OrderEventListener.class);

    // No containerFactory specified - uses Spring Boot's default, which is built
    // from application.yml's Avro consumer config (KafkaAvroDeserializer,
    // specific.avro.reader=true). That's what decodes this into a real
    // typed OrderCreated object instead of a generic byte array.
    @KafkaListener(topics = "commerce.orders.v1")
    public void listen(ConsumerRecord<String, OrderCreated> record) {
        OrderCreated event = record.value();

        log.info("Decoded OrderCreated: orderId={}, customerId={}, total={} {}, status={}",
                event.getOrderId(), event.getCustomerId(), event.getOrderTotal(),
                event.getCurrency(), event.getStatus());

        for (Header header : record.headers()) {
            log.info("  header: {} = {}", header.key(),
                    new String(header.value(), StandardCharsets.UTF_8));
        }
    }
}
