package com.orderservice.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import com.orderservice.models.Order;

public interface OrderDao extends JpaRepository<Order, String> {

}
