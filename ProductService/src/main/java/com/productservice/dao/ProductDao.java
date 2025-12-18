package com.productservice.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.productservice.models.Product;

@Repository
public interface ProductDao extends JpaRepository<Product, String>{

}
