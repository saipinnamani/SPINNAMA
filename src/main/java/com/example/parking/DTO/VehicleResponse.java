package com.example.parking.DTO;

import com.example.parking.entity.Vehicle;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
public class VehicleResponse {
    private String message;
    private Vehicle vehicle;
    
    
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Vehicle getVehicle() {
		return vehicle;
	}
	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}
}