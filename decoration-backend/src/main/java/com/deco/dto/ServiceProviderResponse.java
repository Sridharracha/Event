package com.deco.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
public class ServiceProviderResponse {

    private UUID id;
    private String name;
    private String phone;
    private String serviceType;
    private String city;
    private String description;
    private String email;
    private boolean verified;
    private OffsetDateTime createdAt;

    public ServiceProviderResponse() {}

    public ServiceProviderResponse(UUID id, String name, String phone, String serviceType,
                                   String city, String description, String email,
                                   boolean verified, OffsetDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.serviceType = serviceType;
        this.city = city;
        this.description = description;
        this.email = email;
        this.verified = verified;
        this.createdAt = createdAt;
    }

}
