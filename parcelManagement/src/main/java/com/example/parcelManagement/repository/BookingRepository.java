package com.example.parcelManagement.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.parcelManagement.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Integer>{

	

	Optional<Booking> findByBookingIDAndCustomerId(int bookingId, int customerId);

	List<Booking> findByCustomerId(int customerId);

	List<Booking> findByPaymentTimeBetween(LocalDateTime startDate, LocalDateTime endDate);

	//List<Booking> findByPaymentTimeBetween1(LocalDateTime startDate, LocalDateTime endDate);

}
