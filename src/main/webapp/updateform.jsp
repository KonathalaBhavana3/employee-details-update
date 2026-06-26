<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="com.emp.model.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>update</title>
</head>
<body style="font-family:arial,sans-serif;">
<%
    EmpModel employee=(EmpModel) request.getAttribute("updatelist");
%>
<form action="update" method="post">

  <div style="margin:50px auto;width:500px;height:50px auto;padding: 30px; border-radius:10px;background-color:white;box-shadow:0 0 10px rgba(0,0,0,0.2);">   
      <h2 style="text-align:center;color:#333" >Update Employee</h2>
      <table>
      <tr><td>
      <label for="empid" style="font-weight:bold;">
      
      EmpNo:</label></td><td><input type="text" name="id"  size="40" id="empid" value="<%=employee.getEmpno()%>" readonly></td>
     </tr>
     <tr><td>
      <label for="empname" style="font-weight:bold;">
      Name:</td></label><td><input type="text" name="name" id="empname" size="40" value="<%=employee.getName()%>" ></td>
     </tr>
     <tr><td>
      <label for="gmail" style="font-weight:bold;">
      Gmail:</td></label><td><input type="text" name="gmail" id="gmail" size="40" value="<%=employee.getGmail()%>"></td>
     </tr>
     <tr><td>
      <label for="cmail" style="font-weight:bold;">
      Company Mail:</td></label><td><input type="text" name="cmail" id="cmail" size="40" value="<%=employee.getCompanymail()%>"></td>
     </tr>
     <tr><td>
     <label for="mb" style="font-weight:bold;">
      Mobile Number:</td></label><td><input type="text" name="mobilenumber" size="40" id="mb" value="<%=employee.getMobilenumber()%>"></td>
     </tr>
     <tr><td>
     <label for="gender" style="font-weight:bold;">
     Gender:</td></label><td><input type="text" name="gender" id="gender"  size="40" value="<%=employee.getGender()%>"></td>
     </tr>
     <tr><td>
     <label for="add" style="font-weight:bold;">
      Address:</td></label><td><textarea name="address" cols="40" rows="6"  id="add"><%=employee.getAddress()%></textarea></td>
     </tr>
     <tr>
     <td><input type="submit" value="update" style="background-color:#e8f4ff ;"></td>
     </tr>
     </table>
  </div>   
</form>
</body>
</html>