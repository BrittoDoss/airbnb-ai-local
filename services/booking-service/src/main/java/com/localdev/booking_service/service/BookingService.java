package com.localdev.booking_service.service;

import com.localdev.booking_service.model.Booking;
import com.localdev.booking_service.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository repository;

    public Booking createBooking(Booking booking) {

        List<Booking> conflicts = repository.findOverlappingBookings(
                booking.getListingId(),
                booking.getStartDate(),
                booking.getEndDate()
        );

        if (!conflicts.isEmpty()) {
            log.info("Listing already booked for selected dates");
//            throw new RuntimeException("Listing already booked for selected dates");
        }

        return repository.save(booking);
    }

    public List<Booking> getAll() {
        return repository.findAll();
    }
}