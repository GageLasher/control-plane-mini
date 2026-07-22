package com.fidelity.edp.control_plane_mini.producer;

import com.fidelity.edp.control_plane_mini.common.Environment;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "producers")
@Getter
@Setter
public class Producer {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true)
    private String applicationName;

    @Column(nullable = false)
    private String businessOwner;

    @Column(nullable = false)
    private String technicalOwner;

    @Column(nullable = false)
    private String costCenter;

    @Column(nullable = false)
    private String domain;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Environment environment;

    private String contactOnCall;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProducerStatus status = ProducerStatus.ONBOARDING;

    @CreationTimestamp
    @Column(updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
