package com.hallbooking.system.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "food_services")
public class FoodService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @Enumerated(EnumType.STRING)
    @Column(name = "service_type")
    private FoodServiceType serviceType;

    @Column(name = "price_per_person")
    private Double pricePerPerson;

    // Constructors
    public FoodService() {}

    public FoodService(Booking booking, FoodServiceType serviceType, Double pricePerPerson) {
        this.booking = booking;
        this.serviceType = serviceType;
        this.pricePerPerson = pricePerPerson;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Booking getBooking() { return booking; }
    public void setBooking(Booking booking) { this.booking = booking; }

    public FoodServiceType getServiceType() { return serviceType; }
    public void setServiceType(FoodServiceType serviceType) { this.serviceType = serviceType; }

    public Double getPricePerPerson() { return pricePerPerson; }
    public void setPricePerPerson(Double pricePerPerson) { this.pricePerPerson = pricePerPerson; }
}