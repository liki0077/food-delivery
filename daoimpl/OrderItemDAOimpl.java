package com.resturant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.resturant.dao.OrderItemDAO;
import com.resturant.model.OrderItem;
import com.resturant.util.DBConnection;


public class OrderItemDAOimpl implements OrderItemDAO{
	//	orderItemId, orderId, menuId, quantity, totalAmount
	private String Insert="insert into `orderitem` (`orderItemId`,`orderId`, `menuId`, `quantity`, `totalAmount`) values(?,?,?,?,?)";
	private String Update="update `orderitem` set `orderItemId`=?,`orderId`=?,`menuId`=?,`quantity`=?,`totalAmount`=? where `orderItemId`=?";
	private String Select="select * from `orderitem` where `orderItemId`=?";
	private String SelectAll="select * from `orderitem`";
	private String Delete="delete from `orderitem` where `orderItemId`=?";
	@Override
	public List<OrderItem> getOrderItems() {
		OrderItem o=null;
		List<OrderItem> list=new ArrayList<OrderItem>();
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SelectAll);) 
		{
			
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int orderItemId= res.getInt("orderItemId");
				int orderId= res.getInt("orderId");
				int menuId= res.getInt("menuId");
				int quantity= res.getInt("quantity");
				int totalAmount= res.getInt("totalAmount");
				
				
				o=new OrderItem(orderItemId, orderId, menuId, quantity, totalAmount);
				list.add(o);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	
	
	
	@Override
	public OrderItem getOrderItem(int orderItemId) {
		OrderItem o =null;
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Select);) 
		{

			preparedStatement.setInt(1, orderItemId);
			ResultSet res = preparedStatement.executeQuery();

			while(res.next()) {
				int rest = res.getInt("orderItemId");
				int orderId = res.getInt("orderId");
				int menuId = res.getInt("menuId");
				int quantity = res.getInt("quantity");
				int totalAmount = res.getInt("totalAmount");

				o = new OrderItem(rest, orderId, menuId, quantity, totalAmount);


			}


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return o;
	}
	
	
	@Override
	public void addOrderItem(OrderItem orderItem) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Insert);) 
		{
			
			
			preparedStatement.setInt(1, orderItem.getOrderItemId());
			preparedStatement.setInt(2, orderItem.getOrderId());
			preparedStatement.setInt(3, orderItem.getMenuId());
			preparedStatement.setInt(4, orderItem.getQuantity());
			preparedStatement.setInt(5, orderItem.getTotalAmount());
			
			
			int res = preparedStatement.executeUpdate();
			
			System.out.println(res); 
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	@Override
	public void updateOrderItem(OrderItem orderItem) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Update);) 
		{
			
			preparedStatement.setInt(1, orderItem.getOrderItemId());
			preparedStatement.setInt(2, orderItem.getOrderId());
			preparedStatement.setInt(3, orderItem.getMenuId());
			preparedStatement.setInt(4, orderItem.getQuantity());
			preparedStatement.setInt(5, orderItem.getTotalAmount());
			preparedStatement.setInt(6, orderItem.getOrderItemId());

			
			int res = preparedStatement.executeUpdate();
			
			System.out.println(res); 
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	@Override
	public void deleteOrderItem(int orderItemId) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Delete);) 
		{

			preparedStatement.setInt(1, orderItemId);
			preparedStatement.executeUpdate();



		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
