package com.resturant.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.resturant.daoimpl.UserDAOimpl;
import com.resturant.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/callReg")
public class RegisterServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String username=req.getParameter("username");
		String password = req.getParameter("password");
		String email = req.getParameter("email");
		String num = req.getParameter("pn");
		String address = req.getParameter("address");
		String role = req.getParameter("role");
		
		User user = new User(name, username, password, email, num, address, role);
		UserDAOimpl impl = new UserDAOimpl();
		impl.addUser(user);
		
		PrintWriter out = resp.getWriter();
		
		
		
	} 

}
