package com.aniket.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aniket.entity.Product;


public interface ProductService {
	
	public abstract String saveProduct(Product product);
	
	 Product getById(Integer id);
	 
	 List<Product> getAllProduct();
	 
	 String updateProducts(Integer id, Product product);
	 
	 String deleteProduct(Integer id);
	
	

	List<Product> findByQty(Integer qty);
	
	List<Product> findByCategory(String category);
	
	List<Product> findByPriceLess(Double price);
	
	List<Product> findByPriceGreater(Double price);

}
