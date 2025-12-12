package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="car_table")
public class Car {
	//id,brand,mode,price
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="brand_name",unique = true,nullable = false,length = 30)
	private String brand;
	
	@Column(name="mode_name",nullable = false)
	private String model;
	
	@Column(nullable = false)
	private Double price;
	
	
}

