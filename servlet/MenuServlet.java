package com.resturant.servlet;

import java.io.IOException;
import java.util.List;

import com.resturant.dao.MenuDAO;
import com.resturant.daoimpl.MenuDAOimpl;
import com.resturant.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		Integer resturantId = Integer.parseInt(req.getParameter("resturantId"));
		
		MenuDAO daoImpl = new MenuDAOimpl();
		List<Menu> allMenu = daoImpl.getAllMenueByResturant(resturantId);   
		for (Menu menu : allMenu) {
			System.out.println(menu);
		}
		req.setAttribute("allMenu", allMenu);
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
		
	}

}
