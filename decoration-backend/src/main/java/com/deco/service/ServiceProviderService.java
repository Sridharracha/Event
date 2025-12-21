package com.deco.service;

import com.deco.dto.ServiceProviderRequest;
import com.deco.dto.ServiceProviderResponse;
import com.deco.entity.ServiceProvider;
import com.deco.repository.ServiceProviderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class ServiceProviderService {

    private final ServiceProviderRepository repo;

    @Autowired
    public ServiceProviderService(ServiceProviderRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public ServiceProviderResponse register(ServiceProviderRequest req) {
        // check phone uniqueness
        repo.findByPhone(req.getPhone()).ifPresent(sp -> {
            throw new IllegalArgumentException("Phone number already registered");
        });
        // check email uniqueness
        repo.findByEmail(req.getEmail()).ifPresent(sp ->{
            throw new IllegalArgumentException("Email id already registrered");
        });

        ServiceProvider sp = new ServiceProvider();
        sp.setName(req.getName());
        sp.setPhone(req.getPhone());
        sp.setServiceType(req.getServiceType());
        sp.setCity(req.getCity());
        sp.setEmail(req.getEmail());
        sp.setDescription(req.getDescription());
        sp.setVerified(false);

        ServiceProvider saved = repo.saveAndFlush(sp);
        return map(saved);
    }

    public Page<ServiceProviderResponse> search(String serviceType, String city, int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        Page<ServiceProvider> pageResult;
        if (city != null && !city.isBlank()) {
            pageResult = repo.findByServiceTypeIgnoreCaseContainingAndCityIgnoreCaseContaining(
                    serviceType == null ? "" : serviceType, city, pageable);
        } else {
            pageResult = repo.findByServiceTypeIgnoreCaseContaining(
                    serviceType == null ? "" : serviceType, pageable);
        }
        return pageResult.map(this::map);
    }

    public Optional<ServiceProviderResponse> getById(UUID id) {
        return repo.findById(id).map(this::map);
    }

    @Transactional
    public ServiceProviderResponse verifyProvider(UUID id, boolean verified) {
        ServiceProvider sp = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Provider not found"));
        sp.setVerified(verified);
        ServiceProvider saved = repo.save(sp);
        return map(saved);
    }

    private ServiceProviderResponse map(ServiceProvider sp) {
        return new ServiceProviderResponse(
                sp.getId(),
                sp.getName(),
                sp.getPhone(),
                sp.getServiceType(),
                sp.getCity(),
                sp.getDescription(),
                sp.getEmail(),
                sp.isVerified(),
                sp.getCreatedAt()
        );
    }
}
