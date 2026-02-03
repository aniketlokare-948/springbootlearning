package com.aniket.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.aniket.entity.Product;
import com.aniket.exception.AppExceptionHandler;
import com.aniket.repositoy.ProductRepository;
import com.aniket.service.ProductService;

@RestController
public class ProductController {

    
	@Autowired
	ProductService productService;


	@PostMapping("/saveproduct")
	public ResponseEntity<String> saveProduct(@RequestBody Product product)
	{
		String saveProduct = productService.saveProduct(product);
		
		return new ResponseEntity<String>(saveProduct,HttpStatus.CREATED);
	}
	
	
	@GetMapping("/byid/{id}")
	public ResponseEntity<Product> getById(@PathVariable Integer id)
	{
		
		Product byId = productService.getById(id);
		
		return new ResponseEntity<Product>(byId,HttpStatus.OK);
		
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Product>> getAll(@RequestBody Product product)
	{
		List<Product> allProduct = productService.getAllProduct();
		
		return new ResponseEntity<List<Product>>(allProduct,HttpStatus.OK);
	}
	
	
	@PutMapping("/update/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable Integer id,@RequestBody Product product)
	{
		String updateProducts = productService.updateProducts(id, product);
		
		return new ResponseEntity<String>(updateProducts,HttpStatus.OK);
	}
	
	
	
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Integer id)
	{
		String deleteProduct = productService.deleteProduct(id);
		
		return new ResponseEntity<String>(deleteProduct,HttpStatus.OK);
	}
	
	
	//Custom Method
	@GetMapping("/byqty/{qty}")
	public ResponseEntity<List<Product>> findByQtyGrater(@PathVariable Integer qty)
	{
		List<Product> byQtyGrater = productService.findByQty(qty);
		
		return new ResponseEntity<List<Product>>(byQtyGrater,HttpStatus.OK);
	}
	
	
	@GetMapping("/bycategorystartswith/{category}")
	public ResponseEntity<List<Product>> findbycategory(@PathVariable String category)
	{
		List<Product> byCategory = productService.findByCategory(category);
		
		return new ResponseEntity<List<Product>>(byCategory,HttpStatus.OK);
	}

	
	@GetMapping("/bypriceless/{price}")
	public ResponseEntity<List<Product>> findByPrice(@PathVariable Double price)
	{
		List<Product> byPriceLess = productService.findByPriceLess(price);
		
		return new ResponseEntity<List<Product>>(byPriceLess,HttpStatus.OK);
	}
	
	@GetMapping("/bypricegt/{price}")
	public ResponseEntity<List<Product>> findByPriceGreater(@PathVariable Double price)
	{
		List<Product> byPriceGreater = productService.findByPriceGreater(price);
		
		return new ResponseEntity<List<Product>>(byPriceGreater,HttpStatus.OK);
		
	}
}
