package com.deco.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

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

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // boolean getter should be "isVerified()" to match common Java bean style
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
}
