package com.fidelity.edp.control_plane_mini.producer;

import com.fidelity.edp.control_plane_mini.common.DuplicateResourceException;
import com.fidelity.edp.control_plane_mini.common.NotFoundException;
import com.fidelity.edp.control_plane_mini.producer.dto.CreateProducerRequest;
import com.fidelity.edp.control_plane_mini.producer.dto.ProducerResponse;
import com.fidelity.edp.control_plane_mini.producer.dto.UpdateProducerRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProducerService {

    private final ProducerRepository repository;

    public ProducerService(ProducerRepository repository) {
        this.repository = repository;
    }

    public ProducerResponse create(CreateProducerRequest request) {
        repository.findByApplicationName(request.applicationName()).ifPresent(existing -> {
            throw new DuplicateResourceException(
                    "Producer with applicationName '" + request.applicationName() + "' already exists");
        });

        Producer producer = new Producer();
        producer.setApplicationName(request.applicationName());
        producer.setBusinessOwner(request.businessOwner());
        producer.setTechnicalOwner(request.technicalOwner());
        producer.setCostCenter(request.costCenter());
        producer.setDomain(request.domain());
        producer.setEnvironment(request.environment());
        producer.setContactOnCall(request.contactOnCall());
        producer.setStatus(request.status() != null ? request.status() : ProducerStatus.ONBOARDING);

        return ProducerResponse.from(repository.save(producer));
    }

    public ProducerResponse getById(UUID id) {
        return ProducerResponse.from(findEntityOrThrow(id));
    }

    public List<ProducerResponse> list() {
        return repository.findAll().stream()
                .map(ProducerResponse::from)
                .collect(Collectors.toList());
    }

    public ProducerResponse update(UUID id, UpdateProducerRequest request) {
        Producer producer = findEntityOrThrow(id);

        if (request.businessOwner() != null) producer.setBusinessOwner(request.businessOwner());
        if (request.technicalOwner() != null) producer.setTechnicalOwner(request.technicalOwner());
        if (request.costCenter() != null) producer.setCostCenter(request.costCenter());
        if (request.domain() != null) producer.setDomain(request.domain());
        if (request.environment() != null) producer.setEnvironment(request.environment());
        if (request.contactOnCall() != null) producer.setContactOnCall(request.contactOnCall());
        if (request.status() != null) producer.setStatus(request.status());

        return ProducerResponse.from(repository.save(producer));
    }

    public void delete(UUID id) {
        Producer producer = findEntityOrThrow(id);
        repository.delete(producer);
    }

    private Producer findEntityOrThrow(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producer " + id + " not found"));
    }
}
