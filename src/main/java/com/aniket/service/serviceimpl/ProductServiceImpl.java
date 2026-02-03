package com.aniket.service.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aniket.entity.Product;
import com.aniket.exception.ProductNotFoundException;
import com.aniket.repositoy.ProductRepository;
import com.aniket.service.ProductService;


@Service
public class ProductServiceImpl implements ProductService {
	
	

   @Autowired
   ProductRepository productRepository;	
	
   
	@Override
	public String saveProduct(Product product) {
		Product save = productRepository.save(product);
		
		return "Product save Successfully";
	}
	
	

	@Override
	public Product getById(Integer id) {
		
		Optional<Product> byId = productRepository.findById(id);
		
		if(byId.isPresent())
		{
			Product product = byId.get();
			
			return product;
		}
		else
		{
			throw new ProductNotFoundException("Prodcut Not found with id: "+id);
		}
	}
	
	

	@Override
	public List<Product> getAllProduct() {
		
		List<Product> product = productRepository.findAll();
		
		return product;
	}



	@Override
	public String updateProducts(Integer id, Product product) {
	
		Optional<Product> byId = productRepository.findById(id);
		
		if(byId.isPresent())
		{
			Product products = byId.get();
			products.setName(product.getName());
			products.setPrice(product.getPrice());
			products.setCategory(product.getCategory());
			products.setQty(product.getQty());
			
			productRepository.save(products);
			
			return "Product Upadate Successfully";
		}
		else
		{
			throw new ProductNotFoundException("Prodcut Not found with id: "+id);
		}
	}



	@Override
	public String deleteProduct(Integer id) {
		
		boolean existsById = productRepository.existsById(id);
		
		if(existsById== true)
		{
			productRepository.deleteById(id);
			return "Product delete Sucessfully";
		}
		else
		{
			throw new ProductNotFoundException("Prodcut Not found with id: "+id);
		}
		
	}



	@Override
	public List<Product> findByQty(Integer qty) {
		
		List<Product> findByQtyGreaterThan = productRepository.findByQtyGreaterThan(qty);
		
		return findByQtyGreaterThan;
	}


//Custom Method
	@Override
	public List<Product> findByCategory(String category) {
		
		List<Product> byCategoryStartsWith = productRepository.findByCategoryStartsWith(category);
		
		return byCategoryStartsWith;
	}



	@Override
	public List<Product> findByPriceLess(Double price) {
		List<Product> byPriceLessThan = productRepository.findByPriceLessThan(price);
		
		return byPriceLessThan;
	}



	@Override
	public List<Product> findByPriceGreater(Double price) {
		
		List<Product> byPriceGreaterThan = productRepository.findByPriceGreaterThan(price);
		
		return byPriceGreaterThan;
	}






	
}
