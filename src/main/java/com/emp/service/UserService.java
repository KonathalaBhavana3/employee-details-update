package com.emp.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.emp.model.EmpModel;
import com.emp.model.UserModel;

public class UserService {

	
		public Connection getdbConnection() throws ClassNotFoundException,SQLException {
			Class.forName("oracle.jdbc.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521/Xe","bhavana","root");
			return con;
		}
		public UserModel getUsers(String email) throws ClassNotFoundException,SQLException {
		     UserModel obj=null;
			Connection con = getdbConnection();
			String query="select email,password from login where email=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
			  obj=new UserModel(rs.getString(1),rs.getString(2));
			  }
			return obj;
		}
		public ArrayList<EmpModel> getEmp() throws ClassNotFoundException,SQLException {
			 
		     ArrayList<EmpModel> employee= new ArrayList();
		     Connection con = getdbConnection();
			String query="select empno,name,gmail,company_mail,mobilenumber,gender,address from emp";
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			 while(rs.next()) {
			 EmpModel obj=new EmpModel(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getLong(5),rs.getString(6),rs.getString(7));
			  employee.add(obj);
			  
			}
			return employee;
		}
		public EmpModel getSingleEmp(int empid) throws ClassNotFoundException,SQLException{
			  EmpModel obj=null;
			  Connection con = getdbConnection();
				String query="select * from emp where empno=?";
				PreparedStatement ps = con.prepareStatement(query);
				ps.setInt(1,empid);
				ResultSet rs = ps.executeQuery();
				if(rs.next()) {
				  obj=new EmpModel(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getLong(5),rs.getString(6),rs.getString(7));
				}
				 return obj;
			
		}
		public int UpdateEmp(int empid,String ename,String gmail,String cmail,Long mobilenum,String gender,String address) throws ClassNotFoundException,SQLException{
			  EmpModel obj=null; 
			  Connection con = getdbConnection();
				String query="UPDATE emp SET  name = ?,gmail = ?,company_mail=?,mobilenumber=?,gender=?,address=? where empno=?";
						
				PreparedStatement ps = con.prepareStatement(query);
				
				
				ps.setString(1,ename );
				ps.setString(2,gmail );
				ps.setString(3,cmail );
				ps.setLong(4,mobilenum );
				ps.setString(5,gender );
				ps.setString(6,address );
				ps.setInt(7,empid );
				int result = ps.executeUpdate();
				
				 return result;
			
		}

}


