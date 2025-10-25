package com.hallbooking.system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transport_services")
public class TransportService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @Column(name = "vehicle_type")
    private String vehicleType;

    @Column(name = "seats_per_vehicle")
    private Integer seatsPerVehicle;

    @Column(name = "price_per_trip")
    private Double pricePerTrip;

    @Column(name = "number_of_trips")
    private Integer numberOfTrips;

    @Column(name = "total_vehicles_needed")
    private Integer totalVehiclesNeeded;

    // Constructors
    public TransportService() {}

    public TransportService(Booking booking, String vehicleType, Integer seatsPerVehicle,
                            Double pricePerTrip, Integer numberOfTrips, Integer totalVehiclesNeeded) {
        this.booking = booking;
        this.vehicleType = vehicleType;
        this.seatsPerVehicle = seatsPerVehicle;
        this.pricePerTrip = pricePerTrip;
        this.numberOfTrips = numberOfTrips;
        this.totalVehiclesNeeded = totalVehiclesNeeded;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public Integer getSeatsPerVehicle() { return seatsPerVehicle; }
    public void setSeatsPerVehicle(Integer seatsPerVehicle) { this.seatsPerVehicle = seatsPerVehicle; }

    public Double getPricePerTrip() { return pricePerTrip; }
    public void setPricePerTrip(Double pricePerTrip) { this.pricePerTrip = pricePerTrip; }

    public Integer getNumberOfTrips() { return numberOfTrips; }
    public void setNumberOfTrips(Integer numberOfTrips) { this.numberOfTrips = numberOfTrips; }

    public Integer getTotalVehiclesNeeded() { return totalVehiclesNeeded; }
    public void setTotalVehiclesNeeded(Integer totalVehiclesNeeded) { this.totalVehiclesNeeded = totalVehiclesNeeded; }
}