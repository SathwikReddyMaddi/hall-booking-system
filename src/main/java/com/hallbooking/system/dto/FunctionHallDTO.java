package com.hallbooking.system.dto;

public class FunctionHallDTO {
    private Long id;
    private String name;
    private String address;
    private Integer capacity;
    private String description;
    private Double pricePerDay;
    private Boolean hasAC;
    private Boolean hasParking;
    private Boolean hasCatering;
    private String imageUrl;
    private Double latitude;
    private Double longitude;
    private boolean available;

    // Constructors
    public FunctionHallDTO() {}

    public FunctionHallDTO(Long id, String name, String address, Integer capacity, Double pricePerDay) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.capacity = capacity;
        this.pricePerDay = pricePerDay;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(Double pricePerDay) { this.pricePerDay = pricePerDay; }

    public Boolean getHasAC() { return hasAC; }
    public void setHasAC(Boolean hasAC) { this.hasAC = hasAC; }

    public Boolean getHasParking() { return hasParking; }
    public void setHasParking(Boolean hasParking) { this.hasParking = hasParking; }

    public Boolean getHasCatering() { return hasCatering; }
    public void setHasCatering(Boolean hasCatering) { this.hasCatering = hasCatering; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}