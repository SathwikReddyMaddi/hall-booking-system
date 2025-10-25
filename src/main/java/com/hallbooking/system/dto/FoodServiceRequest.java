package com.hallbooking.system.dto;

import com.hallbooking.system.entity.FoodServiceType;

public class FoodServiceRequest {
    private FoodServiceType serviceType;
    private Double pricePerPerson;

    // Getters and Setters
    public FoodServiceType getServiceType() { return serviceType; }
    public void setServiceType(FoodServiceType serviceType) { this.serviceType = serviceType; }

    public Double getPricePerPerson() { return pricePerPerson; }
    public void setPricePerPerson(Double pricePerPerson) { this.pricePerPerson = pricePerPerson; }
}