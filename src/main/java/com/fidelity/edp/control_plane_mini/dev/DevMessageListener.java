package com.fidelity.edp.control_plane_mini.dev;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class DevMessageListener {

    private static final Logger log = LoggerFactory.getLogger(DevMessageListener.class);

    @KafkaListener(topics = "onboarding.hello", containerFactory = "stringKafkaListenerContainerFactory")
    public void listen(String message) {
        log.info("Received from onboarding.hello: {}", message);
    }
}
