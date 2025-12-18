package com.productservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.productservice.models.Product;
import com.productservice.service.ProductService;

@Controller
@RequestMapping("/products")
@CrossOrigin(origins = "*")
public class ProductContoller {

	@Autowired
	private ProductService productService;
	
	@PostMapping
	public Product addProduct(@RequestBody Product p) {
		System.out.println(p);
		System.out.println("hello addProd");
		return productService.addProduct(p);
	}
	
	
	@GetMapping("/{id}")
	public Product getProduct(@PathVariable String id) {
		return productService.getSingleItem(id);
		
	}
	
	@GetMapping
	public List<Product> getAllProducts() {
	    return productService.getAllProducts();
	}
	
	
	@PutMapping("/{id}")
	public Product updateProduct(@PathVariable String id, @RequestBody Product updatedProduct) {
	    Product existing = productService.getSingleItem(id);
	    if (existing == null) {
	        throw new RuntimeException("Product not found with id: " + id);
	    }

	    // Update only the modifiable fields
	    existing.setName(updatedProduct.getName());
	    existing.setDescription(updatedProduct.getDescription());
	    existing.setPrice(updatedProduct.getPrice());
	    existing.setStockQuantity(updatedProduct.getStockQuantity());
	    existing.setImages(updatedProduct.getImages());
	    existing.setStatus(updatedProduct.getStatus());
	    existing.setRating(updatedProduct.getRating());
	    existing.setUpdatedAt(updatedProduct.getUpdatedAt());

	    return productService.updateProduct(id, existing);
	}

	
	
	@DeleteMapping("/{id}")
	public void deleteProduct(@PathVariable String id) {
		productService.deleteProduct(id);
	}


}
