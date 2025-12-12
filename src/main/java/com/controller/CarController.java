package com.controller;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.CarDTO;
import com.mapper.CarMapper;
import com.service.EmployeeService;
import com.service.impl.CarService;

import lombok.AllArgsConstructor;
import java.util.*;

@RestController
@AllArgsConstructor
@RequestMapping("/car")
public class CarController {
	
	private CarService carserivce;
	
	
	@GetMapping("/getAllCars")
	public ResponseEntity<List<CarDTO>> getallcars() {
		List<CarDTO> car=carserivce.getallcars();
		return new ResponseEntity<>(car,HttpStatusCode.valueOf(200));
	}
	
	@PostMapping("/addCar")
	public ResponseEntity<CarDTO> addingcar(@RequestBody CarDTO carDTO) {
		CarDTO addednewCar=carserivce.addCarIntDB(carDTO);
		return new ResponseEntity<>(addednewCar,HttpStatusCode.valueOf(200));
	}
	
	@GetMapping("/engine")
	public ResponseEntity<String> getEnglineDeatils(){
		String engineType=carserivce.startengine();
		return new ResponseEntity<>(engineType,HttpStatusCode.valueOf(200));
	}


}
