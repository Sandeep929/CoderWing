package com.ims.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ims.demo.model.Product;
import com.ims.demo.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;

	public List<Product> getAllProducts() {
		return repo.findAll();
	}
	
	public Product updateProduct(Long id, Product product) {
		Product existing = repo.findById(id).orElse(null);
		
		if(existing != null) {
			existing.setName(product.getName());
			existing.setQuantity(product.getQuantity());
			existing.setPrice(product.getPrice());
			
			return repo.save(existing);
		}
		
		return null;
	}
	
	public Product addProduct(Product product) {
		return repo.save(product);
	}
	
	public void deleteProduct(Long id){
		repo.deleteById(id);
	}
}
