package com.aniket.repositoy;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aniket.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>  {
	
	List<Product> findByQtyGreaterThan(Integer qty);

	List<Product> findByCategoryStartsWith(String category);
	
	List<Product> findByPriceLessThan(Double price);
	
	List<Product> findByPriceGreaterThan(Double price);
}
