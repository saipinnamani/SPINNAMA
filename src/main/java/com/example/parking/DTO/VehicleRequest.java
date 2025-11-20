package com.example.parking.DTO;

import com.example.parking.entity.Vehicle;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
public class VehicleRequest {
    private String vehicleNo;
    private Vehicle.VehicleType type;
    
    
	public String getVehicleNo() {
		return vehicleNo;
	}
	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}
	public Vehicle.VehicleType getType() {
		return type;
	}
	public void setType(Vehicle.VehicleType type) {
		this.type = type;
	}
}

   
