package com.fidelity.edp.control_plane_mini.consumer;

import com.fidelity.edp.control_plane_mini.common.DuplicateResourceException;
import com.fidelity.edp.control_plane_mini.common.NotFoundException;
import com.fidelity.edp.control_plane_mini.consumer.dto.ConsumerResponse;
import com.fidelity.edp.control_plane_mini.consumer.dto.CreateConsumerRequest;
import com.fidelity.edp.control_plane_mini.consumer.dto.UpdateConsumerRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ConsumerService {

    private final ConsumerRepository repository;

    public ConsumerService(ConsumerRepository repository) {
        this.repository = repository;
    }

    public ConsumerResponse create(CreateConsumerRequest request) {
        repository.findByApplicationNameAndConsumerGroupIdAndEnvironment(
                request.applicationName(), request.consumerGroupId(), request.environment()
        ).ifPresent(existing -> {
            throw new DuplicateResourceException(
                    "Consumer with applicationName '" + request.applicationName()
                            + "', consumerGroupId '" + request.consumerGroupId()
                            + "', environment '" + request.environment() + "' already exists");
        });

        Consumer consumer = new Consumer();
        consumer.setApplicationName(request.applicationName());
        consumer.setConsumerGroupId(request.consumerGroupId());
        consumer.setEnvironment(request.environment());
        consumer.setAccessDurationDays(request.accessDurationDays());
        consumer.setBusinessOwner(request.businessOwner());
        consumer.setTechnicalOwner(request.technicalOwner());
        consumer.setStatus(request.status() != null ? request.status() : ConsumerStatus.ONBOARDING);

        return ConsumerResponse.from(repository.save(consumer));
    }

    public ConsumerResponse getById(UUID id) {
        return ConsumerResponse.from(findEntityOrThrow(id));
    }

    public List<ConsumerResponse> list() {
        return repository.findAll().stream()
                .map(ConsumerResponse::from)
                .collect(Collectors.toList());
    }

    public ConsumerResponse update(UUID id, UpdateConsumerRequest request) {
        Consumer consumer = findEntityOrThrow(id);

        if (request.accessDurationDays() != null) consumer.setAccessDurationDays(request.accessDurationDays());
        if (request.businessOwner() != null) consumer.setBusinessOwner(request.businessOwner());
        if (request.technicalOwner() != null) consumer.setTechnicalOwner(request.technicalOwner());
        if (request.status() != null) consumer.setStatus(request.status());

        return ConsumerResponse.from(repository.save(consumer));
    }

    public void delete(UUID id) {
        Consumer consumer = findEntityOrThrow(id);
        repository.delete(consumer);
    }

    private Consumer findEntityOrThrow(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Consumer " + id + " not found"));
    }
}
