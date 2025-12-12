package com.mapper;

import com.dto.CarDTO;
import com.dto.EmployeeDTO;
import com.entity.Car;

public class CarMapper {

	public static CarDTO dtoToEntity(Car car) {
		return new CarDTO(
				car.getId(),
				car.getBrand(),
				car.getModel(),
				car.getPrice()
				);	
	}
	
	public static Car EntityToDTO(CarDTO carDTO) {
		return new Car(
				carDTO.getId(),
				carDTO.getBrand(),
				carDTO.getModel(),
				carDTO.getPrice()
				);
	}
	
}
