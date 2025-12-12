package com.service.impl;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.dto.ProductDTO;
import com.repository.Productrepo;
import com.service.ProductService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImplement implements ProductService{
	
	private Productrepo productRepo;

	@Override
	public List<ProductDTO> getProductByFilter(List<String> cat, long minprice, long maxprice, long price,
			Direction sortOrder) {
		// TODO Auto-generated method stub
		return null;
	}

//	@Override
//	public List<ProductDTO> getProductByFilter(List<String> cat, long minprice, long maxprice, long price,
//			Direction sortOrder) {
//		productRepo.findAll(Sort.Direction(sortOrder))
//		return null;
//	}
//
//	@Override
//	public List<ProductDTO> getProductByFilter(List<String> cat, long minprice, long maxprice, long price,
//			Direction sortOrder) {
//		// TODO Auto-generated method stub
//		return null;
//	}

}
