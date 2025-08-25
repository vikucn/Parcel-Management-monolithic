package com.example.parcelManagement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.parcelManagement.enums.DeliveryType;
import com.example.parcelManagement.enums.ParcelStatus;

public class BookingHistoryResponse {

	private int bookingId;
    private String rec_name;
    private String rec_address;
    private String rec_mobile;
    private Double weight;
    private String contents_description;
    private DeliveryType delivery_type;
    private LocalDateTime pickup_time;
    private LocalDateTime dropoff_time;
    private ParcelStatus status;
    private LocalDate bookingDate;
	public int getBookingId() {
		return bookingId;
	}
	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}
	public String getRec_name() {
		return rec_name;
	}
	public void setRec_name(String rec_name) {
		this.rec_name = rec_name;
	}
	public String getRec_address() {
		return rec_address;
	}
	public void setRec_address(String rec_address) {
		this.rec_address = rec_address;
	}
	public String getRec_mobile() {
		return rec_mobile;
	}
	public void setRec_mobile(String rec_mobile) {
		this.rec_mobile = rec_mobile;
	}
	public Double getWeight() {
		return weight;
	}
	public void setWeight(Double weight) {
		this.weight = weight;
	}
	public String getContents_description() {
		return contents_description;
	}
	public void setContents_description(String contents_description) {
		this.contents_description = contents_description;
	}
	public DeliveryType getDelivery_type() {
		return delivery_type;
	}
	public void setDelivery_type(DeliveryType delivery_type) {
		this.delivery_type = delivery_type;
	}
	public LocalDateTime getPickup_time() {
		return pickup_time;
	}
	public void setPickup_time(LocalDateTime pickup_time) {
		this.pickup_time = pickup_time;
	}
	public LocalDateTime getDropoff_time() {
		return dropoff_time;
	}
	public void setDropoff_time(LocalDateTime dropoff_time) {
		this.dropoff_time = dropoff_time;
	}
	public ParcelStatus getStatus() {
		return status;
	}
	public void setStatus(ParcelStatus status) {
		this.status = status;
	}
	public LocalDate getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}
    
    
    
}
