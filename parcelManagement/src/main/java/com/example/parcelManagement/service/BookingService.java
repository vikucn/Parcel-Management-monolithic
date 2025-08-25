package com.example.parcelManagement.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.parcelManagement.dto.BookingHistoryResponse;
import com.example.parcelManagement.model.Booking;
import com.example.parcelManagement.repository.BookingRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingService {
	
	 @Autowired
	    private BookingRepository bookingRepository;

	 @Transactional
	    public Booking bookParcel(Booking booking) {
	        // auto set booking date & status at time of booking
	        booking.setDate_of_booking(java.time.LocalDate.now());
	        booking.setPar_status(com.example.parcelManagement.enums.ParcelStatus.CREATED);
	        return bookingRepository.save(booking);
	    }

	    public Booking findBookingByIdAndCustomerId(int bookingId, int customerId) {
	        Optional<Booking> booking = bookingRepository.findByBookingIDAndCustomerId(bookingId, customerId);
	        return booking.orElse(null);
	    }
	    
	    public List<Booking> getPreviousBookings(int customerId) {
	        return bookingRepository.findByCustomerId(customerId);
	    }
	    
	    @Transactional
	    public Booking updatePickup(int bookingId, LocalDateTime pickupTime) {
	        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);

	        if (bookingOpt.isEmpty()) {
	            throw new RuntimeException("Booking not found with id: " + bookingId);
	        }

	        Booking booking = bookingOpt.get();
	        booking.setPickup_time(pickupTime);
	      

	        return bookingRepository.save(booking);
	    }

	    // ✅ Update Drop
	    @Transactional
	    public Booking updateDrop(int bookingId, LocalDateTime dropoffTime) {
	        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);

	        if (bookingOpt.isEmpty()) {
	            throw new RuntimeException("Booking not found with id: " + bookingId);
	        }

	        Booking booking = bookingOpt.get();
	        booking.setDropoff_time(dropoffTime);
	        

	        return bookingRepository.save(booking);
	    }
	    public List<BookingHistoryResponse> getBookingHistory(int customerId) {
	        return bookingRepository.findByCustomerId(customerId)
	                .stream()
	                .map(booking -> {
	                    BookingHistoryResponse dto = new BookingHistoryResponse();
	                    dto.setBookingId(booking.getBookingID());
	                    dto.setRec_name(booking.getRec_name());
	                    dto.setRec_address(booking.getRec_address());
	                    dto.setRec_mobile(booking.getRec_mobileNumber());
	                    dto.setWeight(booking.getWeight());
	                    dto.setContents_description(booking.getContents_description());
	                    dto.setDelivery_type(booking.getDelivery_type());
	                    dto.setPickup_time(booking.getPickup_time());
	                    dto.setDropoff_time(booking.getDropoff_time());
	                    dto.setStatus(booking.getPar_status());
	                    dto.setBookingDate(booking.getDate_of_booking()); // assuming you have createdAt
	                    return dto;
	                })
	                .toList();
	    }
	    
	    public List<Booking> getBookingHistoryWithFilter(LocalDateTime startDate, LocalDateTime endDate) {
	        return bookingRepository.findByPaymentTimeBetween(startDate, endDate);
	    }

}
