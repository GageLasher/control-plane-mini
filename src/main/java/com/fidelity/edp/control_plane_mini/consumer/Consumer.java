package com.fidelity.edp.control_plane_mini.consumer;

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
@Table(name = "consumers")
@Getter
@Setter
public class Consumer {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String applicationName;

    @Column(nullable = false)
    private String consumerGroupId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Environment environment;

    @Column(nullable = false)
    private int accessDurationDays;

    @Column(nullable = false)
    private String businessOwner;

    @Column(nullable = false)
    private String technicalOwner;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ConsumerStatus status = ConsumerStatus.ONBOARDING;

    @CreationTimestamp
    @Column(updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;
}
