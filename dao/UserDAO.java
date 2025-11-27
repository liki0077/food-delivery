package com.resturant.dao;

import java.util.List;

import com.resturant.model.User;

public interface UserDAO {
	
	public List<User> getAllUsers();
	
	User getUser(int id);
	void addUser(User user);
	void updateUser(User user);
	void deleteUser(int id);
	

}
