package com.fidelity.edp.control_plane_mini.producer.dto;

import com.fidelity.edp.control_plane_mini.common.Environment;
import com.fidelity.edp.control_plane_mini.producer.Producer;
import com.fidelity.edp.control_plane_mini.producer.ProducerStatus;

import java.time.Instant;
import java.util.UUID;

public record ProducerResponse(
        UUID id,
        String applicationName,
        String businessOwner,
        String technicalOwner,
        String costCenter,
        String domain,
        Environment environment,
        String contactOnCall,
        ProducerStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static ProducerResponse from(Producer p) {
        return new ProducerResponse(
                p.getId(),
                p.getApplicationName(),
                p.getBusinessOwner(),
                p.getTechnicalOwner(),
                p.getCostCenter(),
                p.getDomain(),
                p.getEnvironment(),
                p.getContactOnCall(),
                p.getStatus(),
                p.getCreatedAt(),
                p.getUpdatedAt()
        );
    }
}
