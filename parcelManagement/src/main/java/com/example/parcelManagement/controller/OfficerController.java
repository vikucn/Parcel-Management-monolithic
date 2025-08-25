package com.example.parcelManagement.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.parcelManagement.dto.BookingHistoryResponse;
import com.example.parcelManagement.dto.BookingStatusUpdateRequest;
import com.example.parcelManagement.dto.LoginRequest;
import com.example.parcelManagement.dto.LoginResponse;
import com.example.parcelManagement.model.Booking;
import com.example.parcelManagement.model.Officer;
import com.example.parcelManagement.model.User;
import com.example.parcelManagement.repository.BookingRepository;
import com.example.parcelManagement.repository.UserRepository;
import com.example.parcelManagement.service.BookingService;
import com.example.parcelManagement.service.OfficerService;

@RestController

public class OfficerController {

	  @Autowired
	    private OfficerService officerService;
	  
	  @Autowired
	  private UserRepository userRepository;
	  
	  @Autowired
	  private BookingService bookingService;
	  
	  @Autowired
	  private BookingRepository bookingRepository;

	    // Backend-only registration
	    @PostMapping("/registerOfficer")
	    public ResponseEntity<Officer> registerOfficer(@RequestBody User user) {
	        Officer officer = officerService.registerOfficer(user);
	        return ResponseEntity.ok(officer);
	    }
	
	    
		@PostMapping("/login/officer")
		  public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
	        User user = userRepository.findByEmail(loginRequest.getEmail());

	        if (user == null) {
	            return ResponseEntity.status(404).body("User not found!");
	        }

	        if (!user.getPassword().equals(loginRequest.getPassword())) {
	            return ResponseEntity.status(401).body("Invalid credentials!");
	        }

	        LoginResponse response = new LoginResponse(
	                "Login successful!",
	                user.getName(),
	                user.getEmail(),
	                user.getRole()
	        );

	        return ResponseEntity.ok(response);
	    }
		
	    // ✅ Update Pickup
	    @PutMapping("/pickup/{bookingId}")
	    public ResponseEntity<Booking> updatePickup(
	            @PathVariable int bookingId,
	            @RequestParam String pickupTime // in ISO format: "2025-08-23T10:15:30"
	    ) {
	        LocalDateTime pickupDateTime = LocalDateTime.parse(pickupTime.trim());
	        Booking booking = bookingService.updatePickup(bookingId, pickupDateTime);
	        return ResponseEntity.ok(booking);
	    }

	    // ✅ Update Drop
	    @PutMapping("/drop/{bookingId}")
	    public ResponseEntity<Booking> updateDrop(
	            @PathVariable int bookingId,
	            @RequestParam String dropTime // in ISO format
	    ) {
	        LocalDateTime dropDateTime = LocalDateTime.parse(dropTime.trim());
	        Booking booking = bookingService.updateDrop(bookingId, dropDateTime);
	        return ResponseEntity.ok(booking);
	    }
	    
	    @PutMapping("/bookings/{bookingId}/status")
	    public ResponseEntity<?> updateBookingStatus(
	            @PathVariable int bookingId,
	            @RequestBody BookingStatusUpdateRequest request) {

	        return bookingRepository.findById(bookingId)
	                .map(booking -> {
	                    booking.setPar_status(request.getStatus()); // still saving as String
	                    bookingRepository.save(booking);
	                    return ResponseEntity.ok("Booking status updated to " + request.getStatus());
	                })
	                .orElseGet(() -> ResponseEntity.badRequest().body("Booking not found"));
	    }
	    
	    @GetMapping("/history/{customerId}")
	    public ResponseEntity<List<BookingHistoryResponse>> getBookingHistory(
	            @PathVariable int customerId) {
	        List<BookingHistoryResponse> history = bookingService.getBookingHistory(customerId);
	        if (history.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        }
	        return ResponseEntity.ok(history);
	    }
	    
	   

		
	
}
