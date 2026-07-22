package com.fidelity.edp.control_plane_mini.consumer.dto;

import com.fidelity.edp.control_plane_mini.common.Environment;
import com.fidelity.edp.control_plane_mini.consumer.ConsumerStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateConsumerRequest(
        @NotBlank String applicationName,
        @NotBlank String consumerGroupId,
        @NotNull Environment environment,
        @Min(1) int accessDurationDays,
        @NotBlank String businessOwner,
        @NotBlank @Email String technicalOwner,
        ConsumerStatus status
) {
}
