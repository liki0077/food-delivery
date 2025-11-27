package com.resturant.model;


public class Resturant {
	
	private int resturantId;
	private String name;
	private String address;
	private String phoneNumber;
	private String cusineType;
	private String deliveryTime;
	private int adminUserId;
	private int rating;
	private String isActive;
	private String imagePath;
	
	public Resturant() {
		// TODO Auto-generated constructor stub
	}

	public Resturant(int resturantId, String name, String address, String phoneNumber, String cusineType,
			String deliveryTime, int adminUserId, int rating, String isActive, String imagePath) {
		super();
		this.resturantId = resturantId;
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.cusineType = cusineType;
		this.deliveryTime = deliveryTime;
		this.adminUserId = adminUserId;
		this.rating = rating;
		this.isActive = isActive;
		this.imagePath = imagePath;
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getCusineType() {
		return cusineType;
	}

	public void setCusineType(String cusineType) {
		this.cusineType = cusineType;
	}

	public String getDeliveryTime() {
		return deliveryTime;
	}

	public void setDeliveryTime(String deliveryTime) {
		this.deliveryTime = deliveryTime;
	}

	public int getAdminUserId() {
		return adminUserId;
	}

	public void setAdminUserId(int adminUserId) {
		this.adminUserId = adminUserId;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	@Override
	public String toString() {
		return "Resturant : ["+name+" "+rating+" ]";
	}
	
	
	
}
