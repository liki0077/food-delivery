package com.resturant.model;

public class CartItem {
	
	private int itemId;
	private int resturantId;
	private String name;
	private int quantity;
	private int price;
	
	public CartItem() {
		// TODO Auto-generated constructor stub
	}


	

	public CartItem(int itemId, int resturantId, String name, int quantity, int price) {
		super();
		this.itemId = itemId;
		this.resturantId = resturantId;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}
	
	

public int getItemId() {
		return itemId;
	}




	public void setItemId(int itemId) {
		this.itemId = itemId;
	}




	public int getResturantId() {
		return resturantId;
	}




	public void setResturantId(int resturantId) {
		this.resturantId = resturantId;
	}




	public String getName() {
		return name;
	}




	public void setName(String name) {
		this.name = name;
	}




	public int getQuantity() {
		return quantity;
	}




	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}




	public int getPrice() {
		return price;
	}




	public void setPrice(int price) {
		this.price = price;
	}




@Override
	public String toString() {
		return "Cart : ["+name+" "+quantity+" "+price+" ] ";
	}
}