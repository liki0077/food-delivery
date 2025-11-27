package com.resturant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.resturant.dao.OrderDAO;
import com.resturant.model.Order;
import com.resturant.util.DBConnection;

public class OrderDAOimpl implements OrderDAO {
//	orderId, resturantId, userId, orderDate, totalAmount, status
	
	
	private String Insert="insert into `order` (`orderId`, `resturantId`, `userId`, `orderDate`, `totalAmount`, `status`) values(?,?,?,?,?,?)";
	private String Update="update `order` set `orderId`=?,`resturantId`=?,`userId`=?,`orderDate`=?,`totalAmount`=?,`status`=? where  `orderId`=?";
	private String Select="select * from `order` where `orderId`=?";
	private String SelectAll="select * from `order`";
	private String Delete="delete from `order` where `orderId`=?";

	@Override
	public List<Order> getAllOrders() {
		Order o =null;
		List<Order> list=new ArrayList<Order>();
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SelectAll);) 
		{
			
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int Id=res.getInt("orderId");
				int resturantId=res.getInt("resturantId");
				int userId=res.getInt("userId");
				String orderDate = res.getString("orderDate");
				int totalAmount=res.getInt("totalAmount");
				String status = res.getString("status");
				
				 o = new Order(Id, resturantId, userId, orderDate, totalAmount, status);
				list.add(o);
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Order getOrder(int orderId) {
		Order o =null;
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Select);) 
		{
			
			preparedStatement.setInt(1, orderId);
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int Id=res.getInt("orderId");
				int resturantId=res.getInt("resturantId");
				int userId=res.getInt("userId");
				String orderDate = res.getString("orderDate");
				int totalAmount=res.getInt("totalAmount");
				String status = res.getString("status");
				
				 o = new Order(Id, resturantId, userId, orderDate, totalAmount, status);				
				
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return o;

	}

	@Override
	public void addOrder(Order order) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Insert);) 
		{
			
			
			preparedStatement.setInt(1, order.getOrderId());
			preparedStatement.setInt(2, order.getResturantId());
			preparedStatement.setInt(3, order.getUserId());
			preparedStatement.setString(4, order.getOrderDate());
			preparedStatement.setInt(5, order.getTotalAmount());
			preparedStatement.setString(6, order.getStatus());
			
			
			int res = preparedStatement.executeUpdate();
			
			System.out.println(res); 
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void updateOrder(Order order) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Update);) 
		{
			preparedStatement.setInt(1, order.getOrderId());
			preparedStatement.setInt(2, order.getResturantId());
			preparedStatement.setInt(3, order.getUserId());
			preparedStatement.setString(4, order.getOrderDate());
			preparedStatement.setInt(5, order.getTotalAmount());
			preparedStatement.setString(6, order.getStatus());
			preparedStatement.setInt(7, order.getOrderId());


			
			int res = preparedStatement.executeUpdate();
			
			System.out.println(res); 
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrder(int orderId) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Delete);) 
		{
			
			preparedStatement.setInt(1, orderId);
			preparedStatement.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
	}

}
