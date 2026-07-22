package com.fidelity.edp.control_plane_mini.consumer.dto;

import com.fidelity.edp.control_plane_mini.consumer.ConsumerStatus;
import jakarta.validation.constraints.Email;

public record UpdateConsumerRequest(
        Integer accessDurationDays,
        String businessOwner,
        @Email String technicalOwner,
        ConsumerStatus status
) {
}
