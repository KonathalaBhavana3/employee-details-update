package com.emp.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.model.EmpModel;
import com.emp.service.UserService;


@WebServlet("/employee")
public class EmpServlet extends HttpServlet {
	  UserService userservice=new UserService();
 
	 public void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
	 {
		 try {
			ArrayList<EmpModel> emp=userservice. getEmp();
			request.setAttribute("emplist", emp);
			RequestDispatcher disp =  request.getRequestDispatcher("emplist.jsp");
			disp.forward(request, response);
			
			
		 } catch (ClassNotFoundException e) {
	
			e.printStackTrace();
		 } catch (SQLException e) {
			
			e.printStackTrace();
		 }
	 }
		 public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
		 {
		     doGet(request,response);
		 }
       
    
    

}
