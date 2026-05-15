<%@page import="com.subh.util.AuthorizeRoleEnum"%>
<%@page import="com.subh.util.UserResponceObject"%>
<%@page import="com.subh.util.AuthorisationValidUtil"%>
<%@page import="com.subh.util.UserAuthenticationUtil"%>
<%@page import="com.subh.dao.StudentDAO"%>
<%@page import="com.subh.Entity.Student"%>

<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Student Page</title>
<style type="text/css">
h1{
	text-align: center;
	text-decoration: underline;
}
div {
	display: flex;
	align-items: center;
	justify-content: center;
}
table,thead,tbody,td,th {
	border: 2px solid black;
	border-collapse: collapse;
}

td {
    text-align: center;
	width: 120px;
	height: 30px;
	background-color:lightgreen;
  color:red;
  font-size:20px;
}
th{
  background-color:lightblue;
  color:black;
}
.delete,.update{
text-decoration:none;
color:blue;
font-size:20px;
}
.delete:hover,.update:hover{
 color:red;
}




</style>
</head>
<body>
	
		
	<%!
	private final StudentDAO studentDAO = StudentDAO.getStudentDaoObject();
	private final UserAuthenticationUtil userAuthutil=UserAuthenticationUtil.getAuthenticationObject();
    private final AuthorisationValidUtil autherizeUtil=AuthorisationValidUtil.getAuthorisationValidUtilObject();
	%>
	
		
		<%
     if (!userAuthutil.getCookieAuthenticate(request, response)) {

			RequestDispatcher dispatcher = request.getRequestDispatcher("LoginRequest.html");
			response.setContentType("text/html");
			response.getWriter().println("login first");
			
			dispatcher.include(request, response);
			return;
		}
     
     UserResponceObject authorizeresponse = autherizeUtil.getAuthorisationCheckByCookies(request, response,
				AuthorizeRoleEnum.FETCHSTUDENT);
		if (!authorizeresponse.isStatus()) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("LoginRequest.html");
			response.setContentType("text/html");
			response.getWriter().println("<h1>" + authorizeresponse.getMessage() + "</h1>");
			dispatcher.include(request, response);
			return;
		}
     //authorisation authentication complite
     %>
     <h1>All Student Record</h1>
     <div>
	<table>
		<thead>
			<tr>
				<th>Id</th>
				<th>Name</th>
				<th>Age</th>
				<th>Qualification</th>
				<th>Address</th>
				<th>Update</th>
				<th>Delete</th>
			</tr>
		</thead>
     
		<% 
		List<Student> allStudents = studentDAO.getAllStudent();
		
		for(Student s : allStudents){	
		%>
		
		
		<tbody>
			<tr>
			 	<td><%=s.getId() %></td>
			 	<td><%=s.getName() %></td>
			 	<td><%=s.getAge()%></td>
			 	<td><%=s.getQualification() %></td>
			 	<td><%=s.getAddress() %></td>
			 	<td><a class="update" href="updatestudent.jsp?id=<%=s.getId()%>">Update</a></td>
			 	<td><a class="delete" href="deletestudent?id=<%=s.getId()%>">Delete</a></td>
			 	
			</tr>
		</tbody>
		
		<%
		}
		%>
	</table>
	</div>
	
	
</body>
</html>