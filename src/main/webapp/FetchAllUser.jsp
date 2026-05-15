<%@page import="java.util.List"%>
<%@page import="com.subh.Entity.User"%>
<%@page import="com.subh.util.AuthorizeRoleEnum"%>
<%@page import="com.subh.util.UserResponceObject"%>
<%@page import="com.subh.util.AuthorisationValidUtil"%>
<%@page import="com.subh.util.UserAuthenticationUtil"%>
<%@page import="com.subh.dao.UserDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AllUserDetail</title>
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
     private  final UserDAO userDAO = UserDAO.getUserDaoObject();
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
				AuthorizeRoleEnum.FETCHUSER);
		if (!authorizeresponse.isStatus()) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("LoginRequest.html");
			response.setContentType("text/html");
			response.getWriter().println("<h1>" + authorizeresponse.getMessage() + "</h1>");
			dispatcher.include(request, response);
			return;
		}

      %>
      <h1>All User Record</h1>
     <div>
	<table>
		<thead>
			<tr>
				<th>Id</th>
				<th>Name</th>
				<th>User Role</th>
				<th>UpdateUser</th>
				<th>DeleteUser</th>
				
			</tr>
		</thead>
		
		<% 
		List<User> allUser = userDAO.getAllUser();
		
		for(User u : allUser){	
		%>
		<tbody>
			<tr>
			 	<td><%=u.getUserid() %></td>
			 	<td><%=u.getUsername() %></td>
			 	<td><%=u.getUserrole()%></td>
			 
			 	<td><a class="update" href="UpdateUser.jsp?id=<%=u.getUserid()%>">Update</a></td>
			 	<td><a class="delete" href="DeleteUser.jsp?id=<%=u.getUserid()%>">Delete</a></td>
			 	
			</tr>
		</tbody>
		
		<%
		}
		%>

  </table>
	</div>

</body>
</html>