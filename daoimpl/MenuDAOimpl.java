package com.resturant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.resturant.dao.MenuDAO;
import com.resturant.model.Menu;
import com.resturant.util.DBConnection;


public class MenuDAOimpl implements MenuDAO{

	private String Insert="insert into `menu` (`menuId`, `resturantId`, `itemName`, `description`, `price`, `isAvailable`, `rating`, `imagePath`) values(?,?,?,?,?,?,?,?)";
	private String Update="update `menu` set `menuId`=?,`resturantId`=?,`itemName`=?,`description`=?,`price`=?,`isAvailable`=?,`rating`=?,`imagePath`=? where `menuId`=?  ";
	private String Select="select * from `menu` where `menuId`=?";
	private String SelectAll="select * from `menu`";
	private String SelectFromAllRes="select * from `menu` Where `resturantId`=?";
	private String Delete="delete from `menu` where `menuId`=?";
	
	@Override
	public List<Menu> getAllMenu() {
		Menu m =null;
		List<Menu> list=new ArrayList<Menu>();
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SelectAll);) 
		{
			
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int id1=res.getInt("menuId");
				int resturantId=res.getInt("resturantId");
				String itemName = res.getString("itemName");
				String description = res.getString("description");
				int price=res.getInt("price");
				String isAvailable=res.getString("isAvailable");
				int rating=res.getInt("rating");
				String imagePath = res.getString("imagePath");
				
				m=new Menu(id1, resturantId, itemName, description, price, isAvailable, rating, imagePath);
				list.add(m);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public Menu getMenu(int menuId) {
		Menu m =null;
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Select);) 
		{
			preparedStatement.setInt(1, menuId);
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int id1=res.getInt("menuId");
				int resturantId=res.getInt("resturantId");
				String itemName = res.getString("itemName");
				String description = res.getString("description");
				int price=res.getInt("price");
				String isAvailable=res.getString("isAvailable");
				int rating=res.getInt("rating");
				String imagePath = res.getString("imagePath");
				
				m=new Menu(menuId, resturantId, itemName, description, price, isAvailable, rating, imagePath);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return m;
	}
	
	@Override
	public List<Menu> getAllMenueByResturant(int resturantId) {
		
		Menu m =null;
		List<Menu> list=new ArrayList<Menu>();
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SelectFromAllRes);) 
		{
			
			preparedStatement.setInt(1, resturantId);
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int id1=res.getInt("menuId");
				int rId=res.getInt("resturantId");
				String itemName = res.getString("itemName");
				String description = res.getString("description");
				int price=res.getInt("price");
				String isAvailable=res.getString("isAvailable");
				int rating=res.getInt("rating");
				String imagePath = res.getString("imagePath");
				
				m=new Menu(id1, rId, itemName, description, price, isAvailable, rating, imagePath);
				list.add(m);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;

//	
	}
	

	@Override
	public void addMenu(Menu menu) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Insert);) 

		{

			preparedStatement.setInt(1, menu.getMenuId());
			preparedStatement.setInt(2, menu.getResturantId());
			preparedStatement.setString(3, menu.getItemName());
			preparedStatement.setString(4, menu.getDescription());
			preparedStatement.setInt(5, menu.getPrice());
			preparedStatement.setString(6, menu.getIsAvailable());
			preparedStatement.setInt(7, menu.getRating());
			preparedStatement.setString(8, menu.getImagePath());


			int res = preparedStatement.executeUpdate();

			System.out.println(res); 




		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateMenu(Menu menu) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Update);) 
		{
			preparedStatement.setInt(1, menu.getMenuId());
			preparedStatement.setInt(2, menu.getResturantId());
			preparedStatement.setString(3, menu.getItemName());
			preparedStatement.setString(4, menu.getDescription());
			preparedStatement.setInt(5, menu.getPrice());
			preparedStatement.setString(6, menu.getIsAvailable());
			preparedStatement.setInt(7, menu.getRating());
			preparedStatement.setString(8, menu.getImagePath());
			preparedStatement.setInt(9, menu.getMenuId());



			int res = preparedStatement.executeUpdate();

			System.out.println(res); 	

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
	}

	@Override
	public void deleteMenu(int menuId) {
		try(Connection connection= DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Delete);) 
		{

			preparedStatement.setInt(1, menuId);
			preparedStatement.executeUpdate();



		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
