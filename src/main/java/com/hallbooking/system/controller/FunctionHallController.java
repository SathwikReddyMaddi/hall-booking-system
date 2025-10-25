package com.hallbooking.system.controller;

import com.hallbooking.system.dto.SearchRequest;
import com.hallbooking.system.entity.FunctionHall;
import com.hallbooking.system.service.FunctionHallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/halls")
public class FunctionHallController {

    @Autowired
    private FunctionHallService functionHallService;

    @GetMapping
    public List<FunctionHall> getAllHalls() {
        return functionHallService.getAllHalls();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FunctionHall> getHallById(@PathVariable Long id) {
        Optional<FunctionHall> hall = functionHallService.getHallById(id);
        return hall.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/search")
    public List<FunctionHall> searchHalls(@RequestBody SearchRequest searchRequest) {
        return functionHallService.searchHalls(searchRequest);
    }

    @GetMapping("/search-simple")
    public List<FunctionHall> searchHallsSimple(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime endTime,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Integer minCapacity,
            @RequestParam(required = false) Boolean hasAC) {

        SearchRequest searchRequest = new SearchRequest();
        searchRequest.setStartDate(startDate);
        searchRequest.setEndDate(endDate);
        searchRequest.setStartTime(startTime != null ? startTime : LocalTime.of(9, 0));
        searchRequest.setEndTime(endTime != null ? endTime : LocalTime.of(17, 0));
        searchRequest.setCity(city);
        searchRequest.setMinCapacity(minCapacity);
        searchRequest.setHasAC(hasAC);

        return functionHallService.searchHalls(searchRequest);
    }

    @GetMapping("/cities")
    public List<String> getAvailableCities() {
        return functionHallService.getAllHalls().stream()
                .map(FunctionHall::getCity)
                .distinct()
                .toList();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public FunctionHall createHall(@RequestBody FunctionHall hall) {
        return functionHallService.saveHall(hall);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FunctionHall> updateHall(@PathVariable Long id, @RequestBody FunctionHall hallDetails) {
        Optional<FunctionHall> hall = functionHallService.getHallById(id);
        if (hall.isPresent()) {
            FunctionHall existingHall = hall.get();
            existingHall.setName(hallDetails.getName());
            existingHall.setAddress(hallDetails.getAddress());
            existingHall.setCity(hallDetails.getCity());
            existingHall.setCapacity(hallDetails.getCapacity());
            existingHall.setDescription(hallDetails.getDescription());
            existingHall.setBasePricePerDay(hallDetails.getBasePricePerDay());
            existingHall.setPrice3Hours(hallDetails.getPrice3Hours());
            existingHall.setPrice4Hours(hallDetails.getPrice4Hours());
            existingHall.setPrice6Hours(hallDetails.getPrice6Hours());
            existingHall.setPrice8Hours(hallDetails.getPrice8Hours());
            existingHall.setHasAC(hallDetails.getHasAC());
            existingHall.setHasParking(hallDetails.getHasParking());
            existingHall.setHasCatering(hallDetails.getHasCatering());
            existingHall.setHasTransport(hallDetails.getHasTransport());
            existingHall.setHasFood(hallDetails.getHasFood());
            existingHall.setHasDecoration(hallDetails.getHasDecoration());
            existingHall.setImageUrl(hallDetails.getImageUrl());
            existingHall.setLatitude(hallDetails.getLatitude());
            existingHall.setLongitude(hallDetails.getLongitude());
            existingHall.setAvailable(hallDetails.isAvailable());

            return ResponseEntity.ok(functionHallService.saveHall(existingHall));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteHall(@PathVariable Long id) {
        functionHallService.deleteHall(id);
        return ResponseEntity.ok().build();
    }
}