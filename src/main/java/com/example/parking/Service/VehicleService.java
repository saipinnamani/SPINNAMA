package com.example.parking.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.parking.entity.Vehicle;
import com.example.parking.repository.VehicleRepository;

@Service
public class VehicleService {
	
	@Autowired
	private VehicleRepository repository;
	
	public Vehicle addVehicle(Vehicle vehicleReq) {
		
		Vehicle savedVehicle = repository.save(vehicleReq);	
	    System.out.println("Vehicle added successfully");
	
	    return savedVehicle;
	}
	
	public List<Vehicle> getAllVehicles(){
		return repository.findAll();
	}
	
	public Vehicle getVehicle(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	public void deleteVehicle(Long id) {
		repository.deleteById(id);
	}
	
	public Vehicle updateVehicle(Long id, Vehicle vehicleReq) {
		Vehicle vehicle = repository.findById(id).orElse(null);
		if(vehicle != null) {
			vehicle.setVehicleNo(vehicleReq.getVehicleNo());
			vehicle.setType(vehicleReq.getType());
			vehicle.setUser(vehicleReq.getUser());
			
			return repository.save(vehicle);
		}
		
		return null;
	}

}
