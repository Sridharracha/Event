package com.deco.dto;

public class ServiceProviderRequest {

    private String name;
    private String phone;
    private String serviceType;
    private String city;
    private String email;
    private String description;

    public ServiceProviderRequest() {}

    public ServiceProviderRequest(String name, String phone, String serviceType, String city, String email, String description) {
        this.name = name;
        this.phone = phone;
        this.serviceType = serviceType;
        this.city = city;
        this.email = email;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
