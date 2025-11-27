package com.resturant.dao;

import java.util.List;

import com.resturant.model.Resturant;

public interface ResturantDAO {
	
public List<Resturant> getAllResturants();
	
	Resturant getResturant(int resturantId);
	void addResturant(Resturant resturant);
	void updateResturant(Resturant resturant);
	void deleteResturant(int resturentId);

}
