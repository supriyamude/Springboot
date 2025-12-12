package com.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
	long id;
	  String name;
	  String category;
	  double price;
	  int stockQuantity;
	  LocalDate addedDate;
}
