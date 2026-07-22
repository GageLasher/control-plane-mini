package com.fidelity.edp.control_plane_mini.producer.dto;

import com.fidelity.edp.control_plane_mini.common.Environment;
import com.fidelity.edp.control_plane_mini.producer.ProducerStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateProducerRequest(
        @NotBlank String applicationName,
        @NotBlank String businessOwner,
        @NotBlank @Email String technicalOwner,
        @NotBlank String costCenter,
        @NotBlank String domain,
        @NotNull Environment environment,
        String contactOnCall,
        ProducerStatus status
) {
}
