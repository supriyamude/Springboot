package com.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import com.dto.CarDTO;
import com.entity.Car;
import com.exception.DtoNotFound;
import com.mapper.CarMapper;
import com.mapper.EmployeeMapper;
import com.repository.CarRepository;
import com.service.Engine;

import lombok.AllArgsConstructor;

@Service
@Component
@AllArgsConstructor
public class CarService {
	
	@Autowired
	private CarRepository carrepo;
	
	private final Engine engine;
	
	@Autowired
	public CarService(@Qualifier("Diesel") Engine engine) {
		this.engine=engine;
	}
	

	public String startengine() {
		return engine.StartEngine("petrol");
	}
	
	public List<CarDTO> getallcars() {
		List<Car> gettingCars=carrepo.findAll();
		return gettingCars.stream().map((carsss) ->
		CarMapper.dtoToEntity(carsss))
				.collect(Collectors.toList());
	}
	
	public CarDTO addCarIntDB(CarDTO carDTO) {
		Car cars=CarMapper.EntityToDTO(carDTO);
		CarDTO carsAdded;
		if(cars!=null) {
		Car addedcar=carrepo.save(cars);
		 carsAdded=CarMapper.dtoToEntity(addedcar);
		}
		else {
			throw new DtoNotFound("dto can't be empty");
		}
		return carsAdded;
	}
	
	public String startTheCar() {
		return startengine();
	}
	

}
