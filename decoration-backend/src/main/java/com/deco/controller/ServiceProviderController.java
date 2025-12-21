package com.deco.controller;

import com.deco.dto.ServiceProviderRequest;
import com.deco.dto.ServiceProviderResponse;
import com.deco.service.ServiceProviderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/providers")
public class ServiceProviderController {

    private final ServiceProviderService service;

    @Autowired
    public ServiceProviderController(ServiceProviderService service) {
        this.service = service;
    }

    // Provider self-registration
    @PostMapping("/register")
    public ResponseEntity<ServiceProviderResponse> register(@Valid @RequestBody ServiceProviderRequest req) {
        ServiceProviderResponse created = service.register(req);
        return ResponseEntity.created(URI.create("/api/providers/"))
                .body(created);
    }

    // Search & filter (public)
    @GetMapping
    public ResponseEntity<Page<ServiceProviderResponse>> search(
            @RequestParam(value = "service", required = false) String serviceType,
            @RequestParam(value = "city", required = false) String city,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size,
            @RequestParam(value = "sortBy", defaultValue = "createdAt") String sortBy
    ) {
        Page<ServiceProviderResponse> results = service.search(serviceType, city, page, size, sortBy);
        return ResponseEntity.ok(results);
    }

    // Get provider by id
    @GetMapping("/{id}")
    public ResponseEntity<ServiceProviderResponse> getById(@PathVariable UUID id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Admin-only: verify a provider (mark verified true/false)
    // Protect this endpoint via your security layer (ROLE_ADMIN)
    @PutMapping("/{id}/verify")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ServiceProviderResponse> verify(
            @PathVariable UUID id,
            @RequestParam("verified") boolean verified
    ) {
        ServiceProviderResponse updated = service.verifyProvider(id, verified);
        return ResponseEntity.ok(updated);
    }
}
