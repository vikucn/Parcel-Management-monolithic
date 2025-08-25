package com.example.parcelManagement.dto;

import com.example.parcelManagement.enums.ParcelStatus;

public class BookingStatusUpdateRequest {
	
	private ParcelStatus status;

    public ParcelStatus getStatus() {
        return status;
    }

    public void setStatus(ParcelStatus status) {
        this.status = status;
    }

}
