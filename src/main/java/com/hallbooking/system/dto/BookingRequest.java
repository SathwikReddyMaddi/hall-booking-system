package com.hallbooking.system.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class BookingRequest {

    @NotNull
    private Long hallId;

    @NotNull
    private LocalDate eventStartDate;

    @NotNull
    private LocalDate eventEndDate;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;

    @NotNull
    private Integer numberOfGuests;

    private String specialRequirements;

    private List<FoodServiceRequest> foodServices;
    private TransportServiceRequest transportService;

    // Getters and Setters
    public Long getHallId() { return hallId; }
    public void setHallId(Long hallId) { this.hallId = hallId; }

    public LocalDate getEventStartDate() { return eventStartDate; }
    public void setEventStartDate(LocalDate eventStartDate) { this.eventStartDate = eventStartDate; }

    public LocalDate getEventEndDate() { return eventEndDate; }
    public void setEventEndDate(LocalDate eventEndDate) { this.eventEndDate = eventEndDate; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public Integer getNumberOfGuests() { return numberOfGuests; }
    public void setNumberOfGuests(Integer numberOfGuests) { this.numberOfGuests = numberOfGuests; }

    public String getSpecialRequirements() { return specialRequirements; }
    public void setSpecialRequirements(String specialRequirements) { this.specialRequirements = specialRequirements; }

    public List<FoodServiceRequest> getFoodServices() { return foodServices; }
    public void setFoodServices(List<FoodServiceRequest> foodServices) { this.foodServices = foodServices; }

    public TransportServiceRequest getTransportService() { return transportService; }
    public void setTransportService(TransportServiceRequest transportService) { this.transportService = transportService; }
}