package com.fidelity.edp.control_plane_mini.consumer.dto;

import com.fidelity.edp.control_plane_mini.common.Environment;
import com.fidelity.edp.control_plane_mini.consumer.Consumer;
import com.fidelity.edp.control_plane_mini.consumer.ConsumerStatus;

import java.time.Instant;
import java.util.UUID;

public record ConsumerResponse(
        UUID id,
        String applicationName,
        String consumerGroupId,
        Environment environment,
        int accessDurationDays,
        String businessOwner,
        String technicalOwner,
        ConsumerStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static ConsumerResponse from(Consumer c) {
        return new ConsumerResponse(
                c.getId(),
                c.getApplicationName(),
                c.getConsumerGroupId(),
                c.getEnvironment(),
                c.getAccessDurationDays(),
                c.getBusinessOwner(),
                c.getTechnicalOwner(),
                c.getStatus(),
                c.getCreatedAt(),
                c.getUpdatedAt()
        );
    }
}
