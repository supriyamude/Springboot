package com.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.dto.ProductDTO;
import com.entity.Product;
import com.mapper.ProdcutMapper;
import com.repository.Productrepo;
import com.service.ProductServiceLayer;

@Service
public class ProductService implements ProductServiceLayer {

	private Productrepo productrepo;
	List<Product> allproducts;

	ProductService(Productrepo productrepo) {
		this.productrepo = productrepo;
	}

	public ProductDTO addproductTodb(ProductDTO prd) {
		Product product = ProdcutMapper.DTOToEntity(prd);
		product.setAddedDate(LocalDate.now());
		Product added = productrepo.save(product);
		return ProdcutMapper.entityToDTO(added);
	}

	public List<ProductDTO> getallproductsfromdb() {
		allproducts = productrepo.findAll(Sort.by(Sort.Direction.DESC, "id"));
		return allproducts.stream().map((p) -> ProdcutMapper.entityToDTO(p)).collect(Collectors.toList());
	}

	@Override
	public List<ProductDTO> getProductByCondition(List<String> categoryList, Double maxprice, Double minprice,
			String sort, Direction direction) {
		List<Product> productList = productrepo.findAll(Sort.by(direction, sort));
		List<Product> resultingList = productList.stream()
				.filter(p -> categoryList == null || categoryList.contains(p.getCategory().toLowerCase()))
				.filter(p -> minprice == null || p.getPrice() >= minprice)
				.filter(p -> maxprice == null || p.getPrice() <= maxprice).toList();
		return resultingList.stream().map(prd -> ProdcutMapper.entityToDTO(prd)).collect(Collectors.toList());
	}

	@Override
	public int UpdateStockCount(int id, int count) {
		int result = productrepo.updateStockQuantity(count, id);
		return result;
	}

	@Override
	public List<ProductDTO> getProductsByThresold(int thresold) {
		List<Product> gettingThresold = productrepo.findBystockQuantityLessThan(thresold);
		return gettingThresold.stream().map(p -> ProdcutMapper.entityToDTO(p)).collect(Collectors.toList());
	}

	@Override
	public int calculateDiscountAndUpdate(String category, double min, double max, int per) {
		List<Product> allprd=productrepo.findAll();
		List<Product> cal=allprd.stream()
				.filter(p->p.getPrice()<min)
				.filter(p->p.getPrice()>max)
				.filter(p->p.getCategory().equalsIgnoreCase(category)).toList();
		int counter=0;
		for(Product p:cal) {
			p.setPrice(p.getPrice()-(p.getPrice()*per)/100);
			counter++;
		}
		return counter;
	}

}
