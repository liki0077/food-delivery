package com.resturant.servlet;

import java.io.IOException;
import java.util.List;

import com.resturant.daoimpl.ResturantDAOimpl;
import com.resturant.model.Resturant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		ResturantDAOimpl daoImpl = new ResturantDAOimpl();
		List<Resturant> allResturants = daoImpl.getAllResturants();
		for (Resturant resturant : allResturants) {
			System.out.println(resturant);
			
		}
		req.setAttribute("allResturants", allResturants);
		
		RequestDispatcher rd = req.getRequestDispatcher("resturant.jsp");
		rd.forward(req, resp);
	}
}
