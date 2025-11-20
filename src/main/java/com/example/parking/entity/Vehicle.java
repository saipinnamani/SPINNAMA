package com.example.parking.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "vehicle")
@AllArgsConstructor
@NoArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String vehicleNo;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type", length = 10)
    private VehicleType type;

    public enum VehicleType {
        CAR, BIKE
    }
    
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getVehicleNo() {
		return vehicleNo;
	}

	public void setVehicleNo(String vehicleNo) {
		this.vehicleNo = vehicleNo;
	}

	public VehicleType getType() {
		return type;
	}

	public void setType(VehicleType type) {
		this.type = type;
	}

	
}
