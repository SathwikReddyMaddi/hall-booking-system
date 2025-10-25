package com.hallbooking.system.dto;

public class TransportServiceRequest {
    private String vehicleType;
    private Integer seatsPerVehicle;
    private Double pricePerTrip;
    private Integer numberOfTrips;

    // Getters and Setters
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public Integer getSeatsPerVehicle() { return seatsPerVehicle; }
    public void setSeatsPerVehicle(Integer seatsPerVehicle) { this.seatsPerVehicle = seatsPerVehicle; }

    public Double getPricePerTrip() { return pricePerTrip; }
    public void setPricePerTrip(Double pricePerTrip) { this.pricePerTrip = pricePerTrip; }

    public Integer getNumberOfTrips() { return numberOfTrips; }
    public void setNumberOfTrips(Integer numberOfTrips) { this.numberOfTrips = numberOfTrips; }
}