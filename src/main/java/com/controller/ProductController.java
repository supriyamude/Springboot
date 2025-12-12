package com.controller;

import java.util.Arrays;
import java.util.List;

import org.hibernate.query.SortDirection;
import org.springframework.data.domain.Sort;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dto.ProductDTO;
import com.dto.ResponseAPI;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/product")
@AllArgsConstructor
public class ProductController {

	private com.service.impl.ProductService prodservice;

	@PostMapping("/add-Product")
	public ResponseEntity<ProductDTO> addProductDetails(@RequestBody ProductDTO productDTO) {
		ProductDTO addedProduct = prodservice.addproductTodb(productDTO);
		return new ResponseEntity<>(addedProduct, HttpStatusCode.valueOf(200));
	}

	@GetMapping()
	public ResponseEntity<List<ProductDTO>> getallproducts() {
		List<ProductDTO> getAllProducts = prodservice.getallproductsfromdb();
		return new ResponseEntity<>(getAllProducts, HttpStatusCode.valueOf(201));
	}

	@GetMapping({ "/products" })
	public ResponseEntity<List<ProductDTO>> getProductByDiffArguments(@RequestParam(required = false) String category,
			@RequestParam(required = false) Double maxprice, @RequestParam(required = false) Double minprice,
			@RequestParam(required = false) String sort) {

		List<String> categoryList = null;
		if (category != null && !category.trim().isEmpty()) {
			categoryList = Arrays.asList(category.split(","));
		}
		String sortString = "id";
		Sort.Direction direction = Sort.Direction.ASC;

		if (sort != null && !sort.trim().isEmpty()) {
			sortString = sort.startsWith("-") ? sort.substring(1) : sortString;
			direction = sort.startsWith("-") ? direction.DESC : direction.ASC;
		}

		List<ProductDTO> getAllProducts = prodservice.getProductByCondition(categoryList, maxprice, minprice,
				sortString, direction);
		return new ResponseEntity<>(getAllProducts, HttpStatusCode.valueOf(200));

	}

	@PutMapping("/{id}/restock")
	public ResponseEntity<Void> updateProductQuantity(@PathVariable("id") int Id,
			@RequestParam(required = true) int stockQuantity) {
		int isUpdated = prodservice.UpdateStockCount(Id, stockQuantity);
		if (isUpdated == 0) {
			return new ResponseEntity<>(HttpStatusCode.valueOf(404));
		}
		return new ResponseEntity(HttpStatusCode.valueOf(200));
	}

	@GetMapping("/lowStock")
	public ResponseEntity<List<ProductDTO>> getProductByThresold(@RequestParam(defaultValue = "10") int thresold) {
		List<ProductDTO> getProductsByCategory = prodservice.getProductsByThresold(thresold);
		return new ResponseEntity<>(getProductsByCategory, HttpStatusCode.valueOf(200));
	}

	@GetMapping(value = "/discount", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseAPI calculateDiscount(@RequestParam(required = false) String category,
			@RequestParam(required = false) Double minamount, @RequestParam(required = false) Double maxamount,
			@RequestParam(required = false) Integer percentage) {
		String msg = "";
		if (category.isEmpty() || category.isBlank() || minamount <= 0 || maxamount <= 0 || percentage <= 0
				|| percentage == null) {
//			ResponseAPI rp = new ResponseAPI("All fields (category, minPrice, maxPrice, discountPercent) are required.",
//					0);
			msg = "abc";
		}
		return new ResponseAPI(msg, 0);
	}
//	@GetMapping
//	public ResponseEntity<ProductDTO> getProductsByCondition(
//			@RequestParam(required = false) List<String> category,
//			@RequestParam(required=false) long maxprice,
//			@RequestParam(required=false) long minprice,
//			@RequestParam(required = false,defaultValue="price") long price,
//			@RequestParam(required=false) String sortOrder){
//		List<String> categoryList=null;
//		if (category != null && !category.trim().isEmpty()) {
//			categoryList = Arrays.asList(category.split(","));
//		}
//		}
//		
//		Sort.Direction direction=Sort.Direction.ASC;
//		
//		return new ResponseEntity<>(HttpStatusCode.valueOf(200));
//	}
	
//		}
//		if (percentage >= 1 && percentage <= 90) {
//			ResponseAPI per = new ResponseAPI("Discount percent must be between 1 and 90", 0);
//			return  ResponseEntity.ok(per);
//		}
//		if (minamount > maxamount) {
//			ResponseAPI minmax = new ResponseAPI("min amount should be lesser than maximum amount", 0);
//			return new ResponseEntity<>(minmax, HttpStatusCode.valueOf(404));
//		}
//		int count = prodservice.calculateDiscountAndUpdate(category.toLowerCase(), minamount, maxamount, percentage);
//		if (count > 0) {
//			ResponseAPI result = new ResponseAPI("Discount applied successfully", count);
//			return new ResponseEntity<>(result, HttpStatusCode.valueOf(200));
//		} else {
//			ResponseAPI result = new ResponseAPI("No products found in the given range", 0);
//			return new ResponseEntity<>(result, HttpStatusCode.valueOf(404));
//		}

	/*
	 * 🌐 API Requirements
	 * 
	 * You must implement a few endpoints — think of them like different “features”
	 * of the same module.
	 * 
	 * 1️⃣ Add a New Product
	 * 
	 * POST /products
	 * 
	 * Accept a JSON body with product details (name, category, price,
	 * stockQuantity).
	 * 
	 * Automatically set the addedDate to the current date.
	 * 
	 * Return the created product with its auto-generated id.
	 * 
	 * Response Code: 201 Created
	 * 
	 * 👉 Example use case: An admin adds a new product to inventory.
	 * 
	 * 2️⃣ List All Products with Filtering & Sorting
	 * 
	 * GET /products
	 * 
	 * Return the list of all products.
	 * 
	 * Support optional query parameters:
	 * 
	 * category: Filter by category name(s). Example: /products?category=electronics
	 * or /products?category=electronics,books (Comma-separated means multiple
	 * categories.)
	 * 
	 * minPrice and maxPrice: Price range filter. Example:
	 * /products?minPrice=100&maxPrice=500
	 * 
	 * sort: Sorting order by price or added date.
	 * 
	 * sort=price → ascending by price
	 * 
	 * sort=-price → descending by price
	 * 
	 * sort=addedDate or sort=-addedDate → sort by creation date
	 * 
	 * If no filters are given, return all products sorted by id.
	 * 
	 * Response Code: 200 OK
	 * 
	 * 👉 Example use case: An admin lists only “Electronics” under ₹10,000, sorted
	 * by latest added first.
	 * 
	 * 3️⃣ Restock a Product
	 * 
	 * PUT /products/{id}/restock?quantity=50
	 * 
	 * This endpoint increases the stock quantity for a product.
	 * 
	 * The quantity query parameter specifies how many units are being added.
	 * 
	 * Example: /products/3/restock?quantity=10 means increase stock of product #3
	 * by 10.
	 * 
	 * If the product doesn’t exist → return 404 Not Found.
	 * 
	 * Response Code: 200 OK with updated product details.
	 * 
	 * 👉 Business Logic: You need to read current stock, add given quantity, and
	 * save back the updated product.
	 * 
	 * 4️⃣ Find Low-Stock Products
	 * 
	 * GET /products/low-stock?threshold=10
	 * 
	 * Return all products whose stockQuantity < threshold.
	 * 
	 * The default threshold is 10 if not provided.
	 * 
	 * Example: /products/low-stock?threshold=5 → list products with less than 5 in
	 * stock.
	 * 
	 * Response Code: 200 OK
	 * 
	 * 👉 Business Purpose: Helps management know which items need replenishment
	 * soon.
	 */

}
