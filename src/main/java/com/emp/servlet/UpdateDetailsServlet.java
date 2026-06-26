package com.emp.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.model.EmpModel;
import com.emp.service.UserService;


@WebServlet("/empdetails")
public class UpdateDetailsServlet extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	      UserService userservice=new UserService();
	      System.out.println("details servlet");
	      
	      try {
	    	   
	    	        int empid=Integer.parseInt(request.getParameter("empno"));
	    	     
	    	       EmpModel employee=userservice.getSingleEmp(empid);
	    	       
	    			request.setAttribute("updatelist", employee);
	    			RequestDispatcher disp =  request.getRequestDispatcher("updateform.jsp");
	    			disp.forward(request, response);
	    	     
	      }catch (Exception e) {
			e.printStackTrace();
		}
	      
	}

}
