package com.oleskii.course.controller;

import com.oleskii.course.Entity.Booking;
import com.oleskii.course.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @PostMapping("/{id}/confirm")
    public void confirmBooking(@PathVariable Integer id) {
        bookingService.confirmBooking(id);
    }

    @PostMapping("/{id}/cancel")
    public void cancelBooking(@PathVariable Integer id) {
        bookingService.cancelBooking(id);
    }
}
