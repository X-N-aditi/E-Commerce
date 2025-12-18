package com.orderservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.orderservice.dao.OrderDao;
import com.orderservice.models.Order;

@Service
public class OrderService {

    @Autowired
    private OrderDao orderDao;

    static int orderId = 10000;

    public Order placeOrder(Order order) {
        order.setId(orderId++ + "");
        return orderDao.save(order);
    }

    public List<Order> getAllOrders() {
        return orderDao.findAll();
    }

    public Order getOrder(String id) {
        return orderDao.findById(id).orElseThrow(() -> new RuntimeException("Order not found: " + id));
    }

    public Order updateOrder(String id, Order updatedOrder) {
        Order existing = getOrder(id);
        existing.setStatus(updatedOrder.getStatus());
        existing.setTotalAmount(updatedOrder.getTotalAmount());
        existing.setProductIds(updatedOrder.getProductIds());
        return orderDao.save(existing);
    }

    public void deleteOrder(String id) {
        orderDao.deleteById(id);
    }
}
