package com.example.parking.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="parking_record")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ParkingRecord {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name="vehicle_id")
	private Vehicle vehicle;
	
	@ManyToOne
	@JoinColumn(name="slot_id")
	private ParkingSlot slot;
	
	@Column(name="entry_time",nullable=false)
	private LocalDateTime entryTime;
	
	@Column(name="exit_time")
	private LocalDateTime exitTime;
	
	private Double fee;
	

}
