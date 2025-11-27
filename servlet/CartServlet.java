package com.resturant.servlet;

import java.io.IOException;
import java.net.ResponseCache;

import com.resturant.dao.MenuDAO;
import com.resturant.daoimpl.MenuDAOimpl;
import com.resturant.model.Cart;
import com.resturant.model.CartItem;
import com.resturant.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		
		Integer newResturantId = Integer.parseInt(req.getParameter("resturantId"));
		Integer currentResturantId = (Integer)session.getAttribute("resturantId");
		
		
		if(cart==null||currentResturantId!=newResturantId) {
			cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("resturantId", newResturantId);
		}
		
		String resturantIdParam=req.getParameter("resturantId");
		Integer CurrentResturantId=(Integer) session.getAttribute("resturantId");
		if(resturantIdParam!=null) {
			int newResturantId1=Integer.parseInt(resturantIdParam);
			if(CurrentResturantId==null || !CurrentResturantId.equals(newResturantId1)) {
				cart = new Cart();
				session.setAttribute("cart", cart);
				session.setAttribute("resturantId", newResturantId);
			}
		}
		
		
		
		String action = req.getParameter("action");
		
		if(action.equalsIgnoreCase("add")) {
			addItemToCart(req,cart);
			
		}else if(action.equalsIgnoreCase("update")) {
			UpdateItemToCart(req,cart);
		}else if(action.equalsIgnoreCase("delete")) {
			deleteItemFromCart(req,cart);
		}
		
		resp.sendRedirect("cart.jsp");
	}

	private void deleteItemFromCart(HttpServletRequest req, Cart cart) {
		Integer itemId = Integer.parseInt(req.getParameter("itemId"));
		cart.deleteItem(itemId);
	}

	private void UpdateItemToCart(HttpServletRequest req, Cart cart) {
		Integer itemId = Integer.parseInt(req.getParameter("itemId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		cart.updateItem(itemId, quantity);
		
	}

	private void addItemToCart(HttpServletRequest req, Cart cart) {
		Integer itemId = Integer.parseInt(req.getParameter("itemId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		MenuDAO menuDAOimpl = new MenuDAOimpl();
		Menu menu = menuDAOimpl.getMenu(itemId);
		if(menu!=null) {
			CartItem item = new CartItem(itemId, menu.getResturantId(), menu.getItemName(),quantity,menu.getPrice());
			
			
			cart.addItem(item);
		}
		
	}

}









//<p>Total: ₹<%=cart.getTotalPrice() %></p>