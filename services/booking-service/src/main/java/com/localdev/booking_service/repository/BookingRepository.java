package com.localdev.booking_service.repository;

import com.localdev.booking_service.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("""
        SELECT b FROM Booking b
        WHERE b.listingId = :listingId
        AND (
            (:startDate BETWEEN b.startDate AND b.endDate)
            OR (:endDate BETWEEN b.startDate AND b.endDate)
            OR (b.startDate BETWEEN :startDate AND :endDate)
        )
    """)
    List<Booking> findOverlappingBookings(
            Long listingId,
            LocalDate startDate,
            LocalDate endDate
    );
}