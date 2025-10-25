package com.hallbooking.system.repository;

import com.hallbooking.system.entity.TransportService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransportServiceRepository extends JpaRepository<TransportService, Long> {
}