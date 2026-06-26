package com.emp.servlet;

import java.sql.SQLException;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.emp.model.UserModel;
import com.emp.service.UserService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	UserService userservice=new UserService();
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException{
	try {
		PrintWriter out=response.getWriter();
	String email=request.getParameter("email");
	String password=request.getParameter("password");
	UserModel user=userservice.getUsers(email);	
	if(user!=null && user.getPassword().equals(password))
	{
		RequestDispatcher dispatcher = request.getRequestDispatcher("employee");
		dispatcher.forward(request, response);
	}
	else
	{
		out.println("Invalid Credentials");
	}

		
	} catch (Exception e) {
		e.printStackTrace();
	}
	
			}
}
