package com.fidelity.edp.control_plane_mini.event;

import com.fidelity.edp.commerce.OrderCreated;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class OrderEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(OrderEventPublisher.class);
    private static final String TOPIC = "commerce.orders.v1";

    // This is the SAME KafkaTemplate Spring Boot autoconfigures from application.yml -
    // the one using KafkaAvroSerializer, auto.register.schemas=false. No separate
    // config needed here, unlike the plain-String producer in the dev package.
    private final KafkaTemplate<Object, Object> kafkaTemplate;

    public OrderEventPublisher(KafkaTemplate<Object, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(OrderCreated event) {
        ProducerRecord<Object, Object> record =
                new ProducerRecord<>(TOPIC, event.getCustomerId().toString(), event);

        // Routing metadata goes in headers, not just the payload - our router
        // routes on headers without decoding the Avro body (per Task 9.3).
        record.headers().add(new RecordHeader("event-type",
                "order.created".getBytes(StandardCharsets.UTF_8)));
        record.headers().add(new RecordHeader("lob",
                event.getLob().toString().getBytes(StandardCharsets.UTF_8)));
        record.headers().add(new RecordHeader("customer-id",
                event.getCustomerId().toString().getBytes(StandardCharsets.UTF_8)));
        record.headers().add(new RecordHeader("schema-version",
                "v1".getBytes(StandardCharsets.UTF_8)));
        record.headers().add(new RecordHeader("content-type",
                "application/avro".getBytes(StandardCharsets.UTF_8)));

        kafkaTemplate.send(record).whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("Published OrderCreated {} -> partition {}, offset {}",
                        event.getOrderId(),
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset());
            } else {
                log.error("Failed to publish OrderCreated event - " +
                        "is the schema registered yet? (see scripts/register-schema.sh)", ex);
            }
        });
    }
}
