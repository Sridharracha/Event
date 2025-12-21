package com.deco.repository;

import com.deco.entity.ServiceProvider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ServiceProviderRepository extends JpaRepository<ServiceProvider, UUID> {
    Optional<ServiceProvider> findByPhone(String phone);
    Optional<ServiceProvider> findByEmail(String email);

    // simple search: service type contains and city contains (case-insensitive)
    Page<ServiceProvider> findByServiceTypeIgnoreCaseContainingAndCityIgnoreCaseContaining(
            String serviceType, String city, Pageable pageable);

    Page<ServiceProvider> findByServiceTypeIgnoreCaseContaining(String serviceType, Pageable pageable);
}
