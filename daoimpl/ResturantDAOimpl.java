package com.resturant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.resturant.dao.ResturantDAO;
import com.resturant.model.Resturant;
import com.resturant.util.DBConnection;

public class ResturantDAOimpl implements ResturantDAO {
	
	private String Insert="insert into `resturant` (`resturantId`,`name`, `address`, `phoneNumber`, `cusineType`, `deliverTime`, `adminUserId`, `rating`, `isActive`,`imagePath`) values(?,?,?,?,?,?,?,?,?,?)";
	private String Update="update `resturant` set `resturantId`=?,`name`=?,`address`=?,`phoneNumber`=?,`cusineType`=?,`deliverTime`=?,`adminUserId`=?, `rating`=?, `isActive`=?, `imagePath`=? where `resturantId`=? ";
	private String Select="select * from `resturant` where `resturantId`=?";
	private String SelectAll="select * from `resturant`";
	private String Delete="delete from `resturant` where `resturantId`=?";


	@Override
	public List<Resturant> getAllResturants() {
		Resturant r =null;
		List<Resturant> list=new ArrayList<Resturant>();
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SelectAll);) 
		{
			
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int resturantId=res.getInt("resturantId");
				String name=res.getString("name");
				String address=res.getString("address");
				String phoneNumber=res.getString("phoneNumber");
				String cusineType=res.getString("cusineType");
				String deliverTime=res.getString("deliverTime");
				int adminUserId=res.getInt("adminUserId");
				int rating=res.getInt("rating");
				String isActive=res.getString("isActive");
				String imagePath=res.getString("imagePath");
	
				r=new Resturant(resturantId, name, address, phoneNumber, cusineType, deliverTime, adminUserId, rating, isActive, imagePath);
				list.add(r);
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Resturant getResturant(int resturantId) {
		Resturant r=null;
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Select);) 
		{
			preparedStatement.setInt(1, resturantId);
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int rest=res.getInt("resturantId");
				String name=res.getString("name");
				String address=res.getString("address");
				String phoneNumber=res.getString("phoneNumber");
				String cusineType=res.getString("cusineType");
				String deliverTime=res.getString("deliverTime");
				int adminUserId=res.getInt("adminUserId");
				int rating=res.getInt("rating");
				String isActive=res.getString("isActive");
				String imagePath=res.getString("imagePath");
	
				r=new Resturant(rest, name, address, phoneNumber, cusineType, deliverTime, adminUserId, rating, isActive, imagePath);
			}
			
					
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return r;
	}

	@Override
	public void addResturant(Resturant resturant) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Insert);) 
		{
			
			
			preparedStatement.setInt(1, resturant.getResturantId());
			preparedStatement.setString(2, resturant.getName());
			preparedStatement.setString(3, resturant.getAddress());
			preparedStatement.setString(4, resturant.getPhoneNumber());
			preparedStatement.setString(5, resturant.getCusineType());
			preparedStatement.setString(6, resturant.getDeliveryTime());
			preparedStatement.setInt(7, resturant.getAdminUserId());
			preparedStatement.setInt(8, resturant.getRating());
			preparedStatement.setString(9, resturant.getIsActive());
			preparedStatement.setString(10, resturant.getImagePath());
			
			
			int res = preparedStatement.executeUpdate();
			
			System.out.println(res); 
			
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateResturant(Resturant resturant) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Update);) 
		{
			
			preparedStatement.setInt(1, resturant.getResturantId());
			preparedStatement.setString(2, resturant.getName());
			preparedStatement.setString(3, resturant.getAddress());
			preparedStatement.setString(4, resturant.getPhoneNumber());
			preparedStatement.setString(5, resturant.getCusineType());
			preparedStatement.setString(6, resturant.getDeliveryTime());
			preparedStatement.setInt(7, resturant.getAdminUserId());
			preparedStatement.setInt(8, resturant.getRating());
			preparedStatement.setString(9, resturant.getIsActive());
			preparedStatement.setString(10, resturant.getImagePath());
			preparedStatement.setInt(11, resturant.getResturantId());

			
			
			int res = preparedStatement.executeUpdate();
			
			System.out.println(res); 
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteResturant(int resturentId) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Delete);) 
		{
			
			preparedStatement.setInt(1, resturentId);
			preparedStatement.executeUpdate();
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	

}
