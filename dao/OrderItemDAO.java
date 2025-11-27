package com.resturant.dao;

import java.util.List;

import com.resturant.model.OrderItem;

public interface OrderItemDAO {
	public List<OrderItem> getOrderItems();
	
	OrderItem getOrderItem(int orderItemId);
	void addOrderItem(OrderItem orderItem);
	void updateOrderItem(OrderItem orderItem);
	void deleteOrderItem(int orderItemId);

}
