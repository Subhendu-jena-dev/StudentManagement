<%@page import="com.subh.util.AuthorizeRoleEnum"%>
<%@page import="com.subh.util.UserResponceObject"%>
<%@page import="com.subh.dao.UserDAO"%>
<%@page import="com.subh.util.AuthorisationValidUtil"%>
<%@page import="com.subh.util.UserAuthenticationUtil"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>DeleteUser</title>
</head>
<body>
  <h1>Delete User Form</h1>
     <form action="DeleteUser.jsp" method="post">
     <label for="id">Enter User Id You want to delete</label>
     <input type="number" name="id" id="id">
     <br>
     <input type="submit" value="Delete User"> 
     </form>
  <%!
     private final UserAuthenticationUtil authutil=UserAuthenticationUtil.getAuthenticationObject();
    private final AuthorisationValidUtil authorisationutil=AuthorisationValidUtil.getAuthorisationValidUtilObject();
     private final UserDAO userDAO=UserDAO.getUserDaoObject();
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
				AuthorizeRoleEnum.DELETEUSER);
  if (!authorizeresponse.isStatus()) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("LoginRequest.html");
			response.setContentType("text/html");
			response.getWriter().println("<h1>" + authorizeresponse.getMessage() + "</h1>");
			dispatcher.include(request, response);
			return;
		}
  //authorisation authentication complite
     
     
     %>
     <% 
     String idParam = request.getParameter("id");
if (idParam != null && !idParam.trim().isEmpty()) {
    try {
       
        userDAO.deleteStudent(idParam);
        RequestDispatcher dispatcher = request.getRequestDispatcher("FetchAllUser.jsp");
        dispatcher.forward(request, response);
        return; // stop further processing
    } catch (NumberFormatException e) {
        out.println("<h3 style='color:red;'>Invalid student ID format!</h3>");
    }
}
     %>
     

</body>
</html>