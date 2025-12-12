package com.mapper;

import com.dto.ProductDTO;
import com.entity.Product;

public class ProdcutMapper {

	
	public static ProductDTO entityToDTO(Product prd) {
		return new ProductDTO(
				prd.getId(),
				prd.getName(),
				prd.getCategory(),
				prd.getPrice(),
				prd.getStockQuantity(),
				prd.getAddedDate()
				);
	}
	
	public static Product DTOToEntity(ProductDTO productDTO) {
		return new Product(
				productDTO.getId(),
				productDTO.getName(),
				productDTO.getCategory(),
				productDTO.getPrice(),
				productDTO.getStockQuantity(),
				productDTO.getAddedDate()
				);
	}
}
