package com.resturant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.resturant.dao.UserDAO;
import com.resturant.model.User;
import com.resturant.util.DBConnection;

public class UserDAOimpl implements UserDAO{
	
	
	private String Insert="insert into `user` (`name`,`userName`,`password`,`email`,`phoneNumber`,`address`,`role`,`createdDate`,`lastLoginDate`) values(?,?,?,?,?,?,?,?,?)";
	private String Update="update `user` set `name`=?,`userName`=?,`password`=?,`email`=?,`phoneNumber`=?,`address`=? where `userId`=?  ";
	private String Select="select * from `user` where `userId`=?";
	private String SelectAll="select * from `user`";
	private String Delete="delete from `user` where `userId`=?";
	
	
	@Override
	public List<User> getAllUsers() {
		User u =null;
		List<User> list=new ArrayList<User>();
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SelectAll);) 
		{
			
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int id=res.getInt("userId");
				String name = res.getString("name");
				String username = res.getString("userName");
				String pas = res.getString("password");
				String email = res.getString("email");
				String ph = res.getString("phoneNumber");
				String add = res.getString("address");
				String role = res.getString("role");
				Timestamp date = res.getTimestamp("createdDate");
				Timestamp date1 = res.getTimestamp("lastLoginDate");
				
				u = new User(id, name, username, pas, email, ph, add, role, null, null);
				list.add(u);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public User getUser(int id) {
		User u =null;
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Select);) 
		{
			
			preparedStatement.setInt(1, id);
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int id1=res.getInt("userId");
				String name = res.getString("name");
				String username = res.getString("userName");
				String pas = res.getString("password");
				String email = res.getString("email");
				String ph = res.getString("phoneNumber");
				String add = res.getString("address");
				String role = res.getString("role");
				Timestamp date = res.getTimestamp("createdDate");
				Timestamp date1 = res.getTimestamp("lastLoginDate");
				
				u = new User( id1,name, username, pas, email, ph, add, role,null,null);
				
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return u;
	}

	@Override
	public void addUser(User user) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Insert);) 
		{
			
			preparedStatement.setString(1, user.getName());
			preparedStatement.setString(2, user.getUserName());
			preparedStatement.setString(3, user.getPassword());
			preparedStatement.setString(4, user.getEmail());
			preparedStatement.setString(5, user.getPhoneNumber());
			preparedStatement.setString(6, user.getAddress());
			preparedStatement.setString(7, user.getRole());
			preparedStatement.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			preparedStatement.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			
			int res = preparedStatement.executeUpdate();
			
			System.out.println(res); 
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateUser(User user) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Update);) 
		{
			preparedStatement.setInt(1,user.getId());
			preparedStatement.setString(2, user.getName());
			preparedStatement.setString(3, user.getUserName());
			preparedStatement.setString(4, user.getPassword());
			preparedStatement.setString(5, user.getEmail());
			preparedStatement.setString(6, user.getPhoneNumber());
			preparedStatement.setString(7, user.getAddress());
			preparedStatement.setInt(8,user.getId());

			
			int res = preparedStatement.executeUpdate();
			
			System.out.println(res); 
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void deleteUser(int id) {
		
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Delete);) 
		{
			
			preparedStatement.setInt(1, id);
			preparedStatement.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
