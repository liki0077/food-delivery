package com.resturant.dao;

import java.util.List;

import com.resturant.model.Order;


public interface OrderDAO {
public List<Order> getAllOrders();
	
	Order getOrder(int orderId);
	void addOrder(Order order);
	void updateOrder(Order order);
	void deleteOrder(int orderId);

}
