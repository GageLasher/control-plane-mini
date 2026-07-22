package com.fidelity.edp.control_plane_mini.producer;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ProducerRepository extends JpaRepository<Producer, UUID> {
    Optional<Producer> findByApplicationName(String applicationName);
}
