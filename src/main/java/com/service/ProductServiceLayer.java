package com.service;

import java.util.List;

import org.springframework.data.domain.Sort;

import com.dto.ProductDTO;


public interface ProductServiceLayer {
	public ProductDTO addproductTodb(ProductDTO prd) ;
	public List<ProductDTO> getallproductsfromdb();
	public List<ProductDTO> getProductByCondition(List<String> categoryList,Double maxprice,Double minprice,String sort,Sort.Direction direction);
	public int UpdateStockCount(int id,int count);
	public List<ProductDTO> getProductsByThresold(int thresold);
	public int calculateDiscountAndUpdate(String category,double min,double max,int per);
}
