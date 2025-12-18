package com.productservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.productservice.dao.ProductDao;
import com.productservice.exception.ResourceNotFoundException ;
import com.productservice.models.Product;

@Service
public class ProductService {


	@Autowired
	private ProductDao productDao;
	
	static int pId=1000;
	public Product addProduct(Product p) {
		
		p.setId(pId++ +"");
		return productDao.save(p);
	}
	
	
	public Product getSingleItem(String id) {
		return productDao.findById(id).orElseThrow(() ->new ResourceNotFoundException("With this id resouce nt found" +id));
	}
	
	public List<Product> getAllProducts() {
	    return productDao.findAll();
	}
	
	
	public void deleteProduct(String id) {
	    productDao.deleteById(id);
	}
	
	
	public Product updateProduct(String id, Product updatedProduct) {
        Product existing = getSingleItem(id);

        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setPrice(updatedProduct.getPrice());
        existing.setStockQuantity(updatedProduct.getStockQuantity());
        existing.setImages(updatedProduct.getImages());
        existing.setStatus(updatedProduct.getStatus());
        existing.setRating(updatedProduct.getRating());
        existing.setUpdatedAt(updatedProduct.getUpdatedAt());

        return productDao.save(existing);
    }


	
	
}