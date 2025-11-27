package com.resturant.dao;

import java.util.List;

import com.resturant.model.Menu;


public interface MenuDAO {
public List<Menu> getAllMenu();
	
	Menu getMenu(int menuId);
	void addMenu(Menu menu);
	void updateMenu(Menu menu);
	void deleteMenu(int menuId);
	List<Menu> getAllMenueByResturant(int resturantId);

}
