package com.hallbooking.system.repository;

import com.hallbooking.system.entity.Booking;
import com.hallbooking.system.entity.BookingStatus;
import com.hallbooking.system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
    List<Booking> findByUserOrderByCreatedAtDesc(User user);

    @Query("SELECT COUNT(b) > 0 FROM Booking b WHERE b.hall.id = :hallId AND " +
            "b.status IN (com.hallbooking.system.entity.BookingStatus.PENDING, com.hallbooking.system.entity.BookingStatus.CONFIRMED) AND " +
            "((b.eventStartDate <= :endDate AND b.eventEndDate >= :startDate) AND " +
            "((b.startTime < :bufferEndTime AND b.endTime > :bufferStartTime)))")
    boolean existsConflictingBooking(
            @Param("hallId") Long hallId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("bufferStartTime") LocalTime bufferStartTime,
            @Param("bufferEndTime") LocalTime bufferEndTime);
}