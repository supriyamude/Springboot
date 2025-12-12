package com.entity;

import java.time.LocalDate;

import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="Product_details")
public class Product{
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="Product_ID")
	long id;
	
	@Column(name="Product_name")
	String name;
	
	String category;
	
	@Column(name="Product_price")
	double price;
	
	 int stockQuantity;
	  
	 @CreatedDate
	 @Temporal(TemporalType.DATE)
	 LocalDate addedDate;
}
