package com.example.parking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="parking_slot")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ParkingSlot {
    
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="slot_number", unique=true)
	private String slotNumber;
	
	@Column(name="is_occupied")
	private boolean isOccupied;
	
}
