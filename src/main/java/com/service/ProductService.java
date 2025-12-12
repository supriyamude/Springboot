package com.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;

import com.dto.ProductDTO;

public interface ProductService {

	public List<ProductDTO> getProductByFilter(List<String> cat,long minprice,long maxprice,long price,Direction sortOrder);
}
