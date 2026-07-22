package com.fidelity.edp.control_plane_mini.consumer;

import com.fidelity.edp.control_plane_mini.consumer.dto.ConsumerResponse;
import com.fidelity.edp.control_plane_mini.consumer.dto.CreateConsumerRequest;
import com.fidelity.edp.control_plane_mini.consumer.dto.UpdateConsumerRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/consumers")
public class ConsumerController {

    private final ConsumerService service;

    public ConsumerController(ConsumerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ConsumerResponse> create(@Valid @RequestBody CreateConsumerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping
    public List<ConsumerResponse> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ConsumerResponse getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PatchMapping("/{id}")
    public ConsumerResponse update(@PathVariable UUID id, @RequestBody UpdateConsumerRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
