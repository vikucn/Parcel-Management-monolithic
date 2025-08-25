package com.example.parcelManagement.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.parcelManagement.enums.DeliveryType;
import com.example.parcelManagement.enums.PackingPreference;
import com.example.parcelManagement.enums.ParcelStatus;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;

import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "bookingID")
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	 private int bookingID ;
	
	@Column(nullable = false)
    private String rec_name;
	@Column(nullable = false)
    private String rec_address;
	@Column(nullable = false)
    private int rec_pin;
	@Column(nullable = false)
    private String rec_mobileNumber;
	@Column(nullable = false)
    private Double weight;
	@Column(nullable = false)
    private String contents_description;
	@Enumerated(EnumType.STRING) 
    private DeliveryType delivery_type;
	@Enumerated(EnumType.STRING) 
	private PackingPreference packing_preference;
	
	private  LocalDateTime pickup_time;
	
	private LocalDateTime dropoff_time;

	
	private double par_serviceCost;
    
	private LocalDateTime paymentTime;
	@Enumerated(EnumType.STRING) 
	private ParcelStatus par_status;
 
	private LocalDate date_of_booking;
	
	@ManyToOne
	
	private Customer customer;
	
	

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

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

	public PackingPreference getPacking_preference() {
		return packing_preference;
	}

	public void setPacking_preference(PackingPreference packing_preference) {
		this.packing_preference = packing_preference;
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

	public LocalDateTime getPaymentTime() {
		return paymentTime;
	}

	public void setPaymentTime(LocalDateTime paymentTime) {
		this.paymentTime = paymentTime;
	}

	public ParcelStatus getPar_status() {
		return par_status;
	}

	public void setPar_status(ParcelStatus par_status) {
		this.par_status = par_status;
	}

	public LocalDate getDate_of_booking() {
		return date_of_booking;
	}

	public void setDate_of_booking(LocalDate date_of_booking) {
		this.date_of_booking = date_of_booking;
	}

	@Override
	public String toString() {
		return "Booking [bookingID=" + bookingID + ", rec_name=" + rec_name + ", rec_address=" + rec_address
				+ ", rec_pin=" + rec_pin + ", rec_mobileNumber=" + rec_mobileNumber + ", weight=" + weight
				+ ", contents_description=" + contents_description + ", delivery_type=" + delivery_type
				+ ", packing_preference=" + packing_preference + ", pickup_time=" + pickup_time + ", dropoff_time="
				+ dropoff_time + ", par_serviceCost=" + par_serviceCost + ", payment_time=" + paymentTime
				+ ", par_status=" + par_status + ", date_of_booking=" + date_of_booking + "]";
	}


    
    
	
}
