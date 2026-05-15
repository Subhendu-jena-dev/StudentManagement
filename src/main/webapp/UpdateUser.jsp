<%@page import="com.subh.util.UserResponceObject"%>
<%@page import="com.subh.util.AuthorizeRoleEnum"%>
<%@page import="com.subh.util.AuthorisationValidUtil"%>
<%@page import="com.subh.util.UserAuthenticationUtil"%>
<%@page import="com.subh.Entity.User"%>
<%@page import="com.subh.dao.UserDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <%!
	 private final UserDAO userDAO=UserDAO.getUserDaoObject();
     private final UserAuthenticationUtil authutil=UserAuthenticationUtil.getAuthenticationObject();
     private final AuthorisationValidUtil authorisationutil=AuthorisationValidUtil.getAuthorisationValidUtilObject();
	 %>
	 
	 <%
     if (!authutil.getCookieAuthenticate(request, response)) {

		RequestDispatcher dispatcher = request.getRequestDispatcher("LoginRequest.html");
		response.setContentType("text/html");
		response.getWriter().println("login first");
			dispatcher.include(request, response);
			return;
		}
  
  UserResponceObject authorizeresponse = authorisationutil.getAuthorisationCheckByCookies(request, response,
				AuthorizeRoleEnum.UPDATEUSER);
  if (!authorizeresponse.isStatus()) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("LoginRequest.html");
			response.setContentType("text/html");
			response.getWriter().println("<h1>" + authorizeresponse.getMessage() + "</h1>");
			dispatcher.include(request, response);
			return;
		}
     %>
  
	 <%
	 	Integer id=Integer.parseInt(request.getParameter("id"));
	     User user=userDAO.getUserByUserid(id);
	     if(user==null){%>
	     <h1>No user Present with id :<%=id %></h1>
	     
	    <% }else{ 	 
	    
	 %>
	<h1>User update form</h1>

<form action="UpdateUser.jsp" method="post">
    <input type="hidden" name="id" value="<%= id %>">

    <label>Enter new name:</label><br>
    <input type="text" name="name" value="<%= user.getUsername() %>"><br><br>

    <label>Enter new password:</label><br>
    <input type="text" name="password" value="<%= user.getUserPassword() %>"><br><br>

    <label>Enter new role:</label><br>
    <input type="text" name="userrole" value="<%= user.getUserrole() %>"><br><br>

    <input type="submit" value="Update User">
</form>
<% 
        String name=request.getParameter("name");
		String password=request.getParameter("password");
		String userrole=request.getParameter("userrole");
	
		if(name != null && !name.trim().isEmpty()&&userrole!= null && !userrole.trim().isEmpty()&&password!= null && !password.trim().isEmpty())
		{
			User user1=new User(id,userrole,name,password);
		userDAO.updateUser(user1);
		RequestDispatcher dispatcher=request.getRequestDispatcher("FetchAllUser.jsp");
		dispatcher.forward(request, response);
		}
		%>
   <%
      }
	    
   %>
   

</body>
</html>