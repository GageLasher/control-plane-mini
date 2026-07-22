package com.fidelity.edp.control_plane_mini.producer.dto;

import com.fidelity.edp.control_plane_mini.common.Environment;
import com.fidelity.edp.control_plane_mini.producer.ProducerStatus;
import jakarta.validation.constraints.Email;

public record UpdateProducerRequest(
        String businessOwner,
        @Email String technicalOwner,
        String costCenter,
        String domain,
        Environment environment,
        String contactOnCall,
        ProducerStatus status
) {
}
