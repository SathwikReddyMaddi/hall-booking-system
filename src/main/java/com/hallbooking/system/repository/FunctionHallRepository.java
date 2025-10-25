package com.hallbooking.system.repository;

import com.hallbooking.system.entity.FunctionHall;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface FunctionHallRepository extends JpaRepository<FunctionHall, Long> {
    List<FunctionHall> findByAvailableTrue();

    @Query("SELECT h FROM FunctionHall h WHERE h.available = true AND " +
            "(:city IS NULL OR LOWER(h.city) LIKE LOWER(CONCAT('%', :city, '%'))) AND " +
            "(:minCapacity IS NULL OR h.capacity >= :minCapacity) AND " +
            "(:hasAC IS NULL OR h.hasAC = :hasAC) AND " +
            "h.id NOT IN (" +
            "   SELECT b.hall.id FROM Booking b WHERE " +
            "   b.status IN (com.hallbooking.system.entity.BookingStatus.PENDING, com.hallbooking.system.entity.BookingStatus.CONFIRMED) AND " +
            "   ((b.eventStartDate <= :endDate AND b.eventEndDate >= :startDate) AND " +
            "   ((b.startTime < :bufferEndTime AND b.endTime > :bufferStartTime)))" +
            ")")
    List<FunctionHall> findAvailableHallsWithDateTimeRange(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("bufferStartTime") LocalTime bufferStartTime,
            @Param("bufferEndTime") LocalTime bufferEndTime,
            @Param("city") String city,
            @Param("minCapacity") Integer minCapacity,
            @Param("hasAC") Boolean hasAC);
}