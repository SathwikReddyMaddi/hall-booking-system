package com.hallbooking.system.repository;

import com.hallbooking.system.entity.FoodService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodServiceRepository extends JpaRepository<FoodService, Long> {
}