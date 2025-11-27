package com.resturant.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.resturant.daoimpl.UserDAOimpl;
import com.resturant.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callingServlet")
public class LoginServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		UserDAOimpl dao = new UserDAOimpl();
		List<User> allUsers = dao.getAllUsers();
		
		String name = req.getParameter("name");
		String password = req.getParameter("password");
		PrintWriter out = resp.getWriter();
		
		for (User user : allUsers) {
			if(user.getName().equals(name)) {
				if(user.getPassword().equals(password)) {
					RequestDispatcher rd = req.getRequestDispatcher("home");
					rd.forward(req, resp);
				}
			}
			else {
				out.println("Invalid Credentials");
			}
			
		}
		
	}

}
