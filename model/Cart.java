package com.resturant.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	
	Map<Integer, CartItem> items=new HashMap<Integer, CartItem>();
	
	
	public void addItem(CartItem item){
		int itemId=item.getItemId();
		if(items.containsKey(itemId)) {
			CartItem existingItem=items.get(itemId);
			int newQuantity=item.getQuantity();
			int oldQuantity=existingItem.getQuantity();
			
			int sumQuantity=newQuantity+oldQuantity;
			existingItem.setQuantity(sumQuantity);
		}
		else {
			items.put(itemId, item);
		}
	}
	
	public void updateItem(int id,int quantity) {
		if(items.containsKey(id)) {
			if(quantity<=0) {
				items.remove(id);
			}
			else {
				items.get(id).setQuantity(quantity);
			}
		}
		
	}
	
	public void deleteItem(int id) {
		items.remove(id);
		
	}
	
	
	public Map<Integer, CartItem> getItems(){
		return items;
	}
	
	public double getTotalPrice() {
		return items.values().stream().mapToDouble(item -> item.getPrice()*item.getQuantity()).sum();
	}
	
	public void clear() {
		items.clear();
	}
	

}
