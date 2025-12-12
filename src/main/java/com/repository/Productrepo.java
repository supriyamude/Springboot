package com.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.entity.Product;

import jakarta.transaction.Transactional;

public interface Productrepo extends JpaRepository<Product, Integer>{

	
	@Modifying
	@Transactional
	@Query("update Product p set p.stockQuantity=:count where id=:id")
	int updateStockQuantity(@Param("count") int count,@Param("id") int id);
	
	List<Product> findBystockQuantityLessThan(int thresold); 
}
