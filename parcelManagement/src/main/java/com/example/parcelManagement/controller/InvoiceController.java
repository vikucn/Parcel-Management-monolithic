package com.example.parcelManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.parcelManagement.dto.InvoiceResponse;
import com.example.parcelManagement.model.Booking;
import com.example.parcelManagement.repository.BookingRepository;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {

	
	 @Autowired
	    private BookingRepository bookingRepository;

	    // API: GET /invoice/{bookingId}
//	    @GetMapping("/{bookingId}")
//	    public InvoiceResponse getInvoice(@PathVariable int bookingId) {
//	        Booking booking = bookingRepository.findById(bookingId)
//	                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));
	 
	 @GetMapping("/{bookingId}")
	 public ResponseEntity<InvoiceResponse> getInvoice(@PathVariable int bookingId) {
	 Booking booking = bookingRepository.findById(bookingId)
	 .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));

	        // Map Booking -> InvoiceResponse
	        InvoiceResponse response = new InvoiceResponse();
	        response.setBookingID(booking.getBookingID());
	        response.setRec_name(booking.getRec_name());
	        response.setRec_address(booking.getRec_address());
	        response.setRec_pin(booking.getRec_pin());
	        response.setRec_mobileNumber(booking.getRec_mobileNumber());
	        response.setWeight(booking.getWeight());
	        response.setContents_description(booking.getContents_description());
	        response.setDelivery_type(booking.getDelivery_type());
	        response.setPacking_preference(booking.getPacking_preference());
	        response.setPickup_time(booking.getPickup_time());
	        response.setDropoff_time(booking.getDropoff_time());
	        response.setPar_serviceCost(booking.getPar_serviceCost());
	        response.setPayment_time(booking.getPaymentTime());
	        response.setDate_of_booking(booking.getDate_of_booking());

	        return ResponseEntity.ok(response);
	    }
}
