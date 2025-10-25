package com.hallbooking.system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "function_halls")
public class FunctionHall {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String address;

    @NotBlank
    private String city;

    @NotNull
    private Integer capacity;

    private String description;

    @NotNull
    @Column(name = "base_price_per_day")
    private Double basePricePerDay;

    @NotNull
    @Column(name = "price_3_hours")
    private Double price3Hours;

    @NotNull
    @Column(name = "price_4_hours")
    private Double price4Hours;

    @NotNull
    @Column(name = "price_6_hours")
    private Double price6Hours;

    @NotNull
    @Column(name = "price_8_hours")
    private Double price8Hours;

    @Column(name = "has_ac")
    private Boolean hasAC = false;

    @Column(name = "has_parking")
    private Boolean hasParking = false;

    @Column(name = "has_catering")
    private Boolean hasCatering = false;

    @Column(name = "has_transport")
    private Boolean hasTransport = false;

    @Column(name = "has_food")
    private Boolean hasFood = false;

    @Column(name = "has_decoration")
    private Boolean hasDecoration = false;

    private String imageUrl;

    private Double latitude;

    private Double longitude;

    private boolean available = true;

    // Constructors
    public FunctionHall() {}

    public FunctionHall(String name, String address, String city, Integer capacity,
                        Double basePricePerDay, Double price3Hours, Double price4Hours,
                        Double price6Hours, Double price8Hours) {
        this.name = name;
        this.address = address;
        this.city = city;
        this.capacity = capacity;
        this.basePricePerDay = basePricePerDay;
        this.price3Hours = price3Hours;
        this.price4Hours = price4Hours;
        this.price6Hours = price6Hours;
        this.price8Hours = price8Hours;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getBasePricePerDay() { return basePricePerDay; }
    public void setBasePricePerDay(Double basePricePerDay) { this.basePricePerDay = basePricePerDay; }

    public Double getPrice3Hours() { return price3Hours; }
    public void setPrice3Hours(Double price3Hours) { this.price3Hours = price3Hours; }

    public Double getPrice4Hours() { return price4Hours; }
    public void setPrice4Hours(Double price4Hours) { this.price4Hours = price4Hours; }

    public Double getPrice6Hours() { return price6Hours; }
    public void setPrice6Hours(Double price6Hours) { this.price6Hours = price6Hours; }

    public Double getPrice8Hours() { return price8Hours; }
    public void setPrice8Hours(Double price8Hours) { this.price8Hours = price8Hours; }

    public Boolean getHasAC() { return hasAC; }
    public void setHasAC(Boolean hasAC) { this.hasAC = hasAC; }

    public Boolean getHasParking() { return hasParking; }
    public void setHasParking(Boolean hasParking) { this.hasParking = hasParking; }

    public Boolean getHasCatering() { return hasCatering; }
    public void setHasCatering(Boolean hasCatering) { this.hasCatering = hasCatering; }

    public Boolean getHasTransport() { return hasTransport; }
    public void setHasTransport(Boolean hasTransport) { this.hasTransport = hasTransport; }

    public Boolean getHasFood() { return hasFood; }
    public void setHasFood(Boolean hasFood) { this.hasFood = hasFood; }

    public Boolean getHasDecoration() { return hasDecoration; }
    public void setHasDecoration(Boolean hasDecoration) { this.hasDecoration = hasDecoration; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}