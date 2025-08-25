package com.example.parcelManagement.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.parcelManagement.enums.DeliveryType;
import com.example.parcelManagement.enums.PackingPreference;

public class InvoiceResponse {
	 private int bookingID;
	    private String rec_name;
	    private String rec_address;
	    private int rec_pin;
	    private String rec_mobileNumber;
	    private double weight;
	    private String contents_description;
	    private DeliveryType delivery_type;
	    private PackingPreference packing_preference;
	    private LocalDateTime pickup_time;
	    private LocalDateTime dropoff_time;
	    private double par_serviceCost;
	    private LocalDateTime payment_time;
	    private LocalDate date_of_booking;
		public int getBookingID() {
			return bookingID;
		}
		public void setBookingID(int bookingID) {
			this.bookingID = bookingID;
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
		public int getRec_pin() {
			return rec_pin;
		}
		public void setRec_pin(int rec_pin) {
			this.rec_pin = rec_pin;
		}
		public String getRec_mobileNumber() {
			return rec_mobileNumber;
		}
		public void setRec_mobileNumber(String rec_mobileNumber) {
			this.rec_mobileNumber = rec_mobileNumber;
		}
		public double getWeight() {
			return weight;
		}
		public void setWeight(double weight) {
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
		public void setDelivery_type(DeliveryType deliveryType) {
			this.delivery_type = deliveryType;
		}
		public PackingPreference getPacking_preference() {
			return packing_preference;
		}
		public void setPacking_preference(PackingPreference packingPreference) {
			this.packing_preference = packingPreference;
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
		public double getPar_serviceCost() {
			return par_serviceCost;
		}
		public void setPar_serviceCost(double par_serviceCost) {
			this.par_serviceCost = par_serviceCost;
		}
		public LocalDateTime getPayment_time() {
			return payment_time;
		}
		public void setPayment_time(LocalDateTime payment_time) {
			this.payment_time = payment_time;
		}
		public LocalDate getDate_of_booking() {
			return date_of_booking;
		}
		public void setDate_of_booking(LocalDate date_of_booking) {
			this.date_of_booking = date_of_booking;
		}
	    
	    
}
