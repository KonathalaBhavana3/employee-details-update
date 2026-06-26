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


@WebServlet("/update")
public class UpdateServlet extends HttpServlet {

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	      UserService userservice=new UserService();
	      
	      try {
	    	      int  empid=Integer.parseInt(request.getParameter("id"));
	    	      String ename=request.getParameter("name");
	    	      String gmail=request.getParameter("gmail");
	    	      String cmail=request.getParameter("cmail");
	    	      long mobilenum=Long.parseLong(request.getParameter("mobilenumber"));
	    	      String gender=request.getParameter("gender");
	    	      String address=request.getParameter("address");
	    	      System.out.println("UpdateEmpService");
	    	       int employee=userservice.UpdateEmp(empid,ename,gmail,cmail,mobilenum,gender,address);
	    	       request.setAttribute("updateemp",employee);
	    		RequestDispatcher disp =  request.getRequestDispatcher("employee");
	    			disp.forward(request, response);
	    	     
	      }catch (Exception e) {
			e.printStackTrace();
		}
	      
	}

}
