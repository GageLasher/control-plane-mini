package com.fidelity.edp.control_plane_mini.consumer;

import com.fidelity.edp.control_plane_mini.common.Environment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ConsumerRepository extends JpaRepository<Consumer, UUID> {

    // Natural key = (applicationName, consumerGroupId, environment)
    Optional<Consumer> findByApplicationNameAndConsumerGroupIdAndEnvironment(
            String applicationName, String consumerGroupId, Environment environment);
}
