package com.fidelity.edp.control_plane_mini.dev;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dev")
public class DevPublishController {

    private static final Logger log = LoggerFactory.getLogger(DevPublishController.class);
    private static final String TOPIC = "onboarding.hello";

    private final KafkaTemplate<String, String> kafkaTemplate;

    public DevPublishController(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/publish-test")
    public String publishTest(@RequestBody String message) {
        kafkaTemplate.send(TOPIC, message).whenComplete((SendResult<String, String> result, Throwable ex) -> {
            if (ex == null) {
                log.info("Published to {} -> partition {}, offset {}",
                        TOPIC,
                        result.getRecordMetadata().partition(),
                        result.getRecordMetadata().offset());
            } else {
                log.error("Failed to publish message", ex);
            }
        });
        return "Sent: " + message;
    }
}
