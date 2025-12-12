package com.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dto.ProductDTO;
import com.service.impl.ProductService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/product")
@AllArgsConstructor
public class ProductControllerImpl {

	private ProductService productService;
	
	@GetMapping("/filter")
	public ResponseEntity<ProductDTO> getfilter(
			@RequestParam(required = false) String cat,
			@RequestParam(required = false) long minprice,
			@RequestParam(required=false) long maxprice,
			@RequestParam(defaultValue = "price") String price,
			@RequestParam(required=false) String sortOrder){
		
		List<String> category=null;
		if(cat!=null && !cat.trim().isEmpty()) {
			category=Arrays.asList(cat.split(","));
		}
		
		Sort.Direction order=Sort.Direction.ASC;
		
		
		return new ResponseEntity<ProductDTO>(HttpStatusCode.valueOf(200));
	}
}
