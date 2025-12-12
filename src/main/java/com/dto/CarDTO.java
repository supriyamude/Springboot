package com.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarDTO {
//id,brand,mode,price
	
	private int id;
	private String brand;
	private String model;
	private double price;
	
	
}