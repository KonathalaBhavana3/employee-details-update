<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*,com.emp.model.*,com.emp.service.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table width="70%"  border="1" style="margin:auto; text-align:center;" >
<tr>
<th> EMPNO </th> <th>NAME</th><th>GMAIL</th> <th>COMPANYMAIL</th><th>MobileeNumber</th><th>Gender</th><th>Address</th>
</tr>
<%
    ArrayList<EmpModel> emp=(ArrayList<EmpModel>)request.getAttribute("emplist");
    
    for(EmpModel empl:emp){ 
 %>
 
	<tr>
	<td><a href="./empdetails?empno=<%= empl.getEmpno()%>" style="text-decoration:none; color:#007bff;"><%= empl.getEmpno()%></a> </td>
	<td><%=empl.getName() %></td>
	<td> <%=empl.getGmail() %></td>
	<td> <%=empl.getCompanymail() %></td>
	<td><%=empl.getMobilenumber() %></td>
	<td> <%=empl.getGender() %></td>
	<td> <%=empl.getAddress() %></td>
    </tr>
 <% 
     }
 %>
 </table>
</body>
</html>