package com.example.parcelManagement.controller;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.parcelManagement.dto.LoginRequest;
import com.example.parcelManagement.dto.LoginResponse;
import com.example.parcelManagement.model.Booking;
import com.example.parcelManagement.model.Customer;
import com.example.parcelManagement.model.User;
import com.example.parcelManagement.repository.UserRepository;
import com.example.parcelManagement.service.BookingService;
import com.example.parcelManagement.service.CustomerService;

@RestController
public class CustomerController {

	
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private BookingService bookingService;
	
	
	@PostMapping("/customer/register")
	public Customer registerCustomer(@RequestBody Customer customer) {
		return customerService.insert(customer);
	}
	
	
	@PostMapping("/login")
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
	
	@GetMapping("/{customerId}/tracking/{bookingId}")
	public ResponseEntity<?> trackBooking(@PathVariable int customerId, @PathVariable int bookingId) {
	    Booking booking = bookingService.findBookingByIdAndCustomerId(bookingId, customerId);

	    if (booking == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                             .body("No booking found with this ID for given customer");
	    }

	    Map<String, Object> trackingDetails = new LinkedHashMap<>();
	    trackingDetails.put("bookingId", booking.getBookingID());
	    trackingDetails.put("receiverName", booking.getRec_name());
	    trackingDetails.put("deliveryType", booking.getDelivery_type());
	    trackingDetails.put("status", booking.getPar_status());
	    trackingDetails.put("pickupTime", booking.getPickup_time());
	    trackingDetails.put("dropoffTime", booking.getDropoff_time());

	    return ResponseEntity.ok(trackingDetails);
	}
	
	 @GetMapping("/{customerId}/bookings")
	    public ResponseEntity<?> getPreviousBookings(@PathVariable int customerId) {
	        List<Booking> bookings = bookingService.getPreviousBookings(customerId);

	        if (bookings.isEmpty()) {
	            return ResponseEntity.ok(List.of());
	        }

	        // Build response with limited details
	        List<Map<String, Object>> response = new ArrayList<>();
	        for (Booking booking : bookings) {
	            Map<String, Object> bookingDetails = new LinkedHashMap<>();
	            bookingDetails.put("bookingId", booking.getBookingID());
	            bookingDetails.put("receiverName", booking.getRec_name());
	            bookingDetails.put("deliveryType", booking.getDelivery_type());
	            bookingDetails.put("status", booking.getPar_status());
	            bookingDetails.put("pickupTime", booking.getPickup_time());
	            bookingDetails.put("dropoffTime", booking.getDropoff_time());
	            response.add(bookingDetails);
	        }

	        return ResponseEntity.ok(response);
	    }
}
