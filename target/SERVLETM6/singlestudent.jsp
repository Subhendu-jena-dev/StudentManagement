<%@page import="jakarta.servlet.RequestDispatcher"%>
<%@page import="com.subh.Entity.Student"%>
<%@page import="com.subh.util.AuthorizeRoleEnum"%>
<%@page import="com.subh.util.UserResponceObject"%>
<%@page import="com.subh.util.AuthorisationValidUtil"%>
<%@page import="com.subh.util.UserAuthenticationUtil"%>
<%@page import="com.subh.dao.StudentDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <!--<div>
        <form action="./singlestudent.jsp">
            <h1>Enter Student ID</h1>
            <input type="number" name="id" placeholder="Enter ID">
            <button type="submit">Fetch Student</button>
        </form>
    </div> -->
     <%! 
      private final StudentDAO studentdao=StudentDAO.getStudentDaoObject();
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
     
     <%
     Integer id=Integer.parseInt(request.getParameter("id"));
		Student student=studentdao.getSingleStudent(id);
		if (student==null) {
			%>
			
			<h1> student with <%= id %>  not present in data base </h1>;
		<%
		return;
		}else{
		
		%>
		<h1> Name :<%=student.getName()%>, age:<%=student.getAge()%> ,qualification :<%=student.getQualification() %>,address:<%=student.getAddress() %></h1>
		<%}
		%>
		
</body>
</html>