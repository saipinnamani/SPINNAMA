package com.example.parking.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.parking.Service.VehicleService;
import com.example.parking.entity.Vehicle;

@RestController
@RequestMapping("/parking/vehicle")
public class VehicleController {
	
	@Autowired
	private VehicleService service;
	 
	@GetMapping("/{id}")
	public Vehicle vehicleStatus(@PathVariable Long id) { 
	    return service.getVehicle(id);
	}
	
	@GetMapping
    public List<Vehicle> getAllVehicles(){
    	return service.getAllVehicles();    	
    }
	
	@PostMapping
	public Vehicle addVehicle(@RequestBody Vehicle vehicleReq){
	    return service.addVehicle(vehicleReq);
	}
	
	@DeleteMapping("/{id}")
	public void deleteVehicle(@PathVariable Long id) {
		service.deleteVehicle(id);
	}
	
	@PutMapping("/{id}")
	public Vehicle updateVehicle(@PathVariable Long id,@RequestBody Vehicle vehicleReq) {
		return service.updateVehicle(id,vehicleReq);
	}
}

