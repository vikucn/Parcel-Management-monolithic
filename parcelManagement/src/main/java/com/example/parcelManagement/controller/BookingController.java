package com.example.parcelManagement.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.parcelManagement.model.Booking;
import com.example.parcelManagement.service.BookingService;

@RestController
public class BookingController {

	
	@Autowired
    private BookingService bookingService;

    @PostMapping("/book")
    public ResponseEntity<Booking> bookParcel(@RequestBody Booking booking) {
    	return ResponseEntity.ok(bookingService.bookParcel(booking));
    }
    
    @GetMapping("/filter")
    public ResponseEntity<List<Booking>> getAllBookingsWithFilter(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam("endDate")   @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate
    ) {
        return ResponseEntity.ok(bookingService.getBookingHistoryWithFilter(startDate, endDate));
    }
	
}
