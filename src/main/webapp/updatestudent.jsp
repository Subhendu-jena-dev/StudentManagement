<%@ page import="com.subh.Entity.Student"%>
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
	 
	 <%!
	 	StudentDAO studentdao=StudentDAO.getStudentDaoObject();
	 %>
	 <%
	 	Integer id=Integer.parseInt(request.getParameter("id"));
	     Student student=studentdao.getSingleStudent(id);
	     if(student==null){%>
	     <h1>No Student Present with id :<%=id %></h1>
	     
	    <% }else{ 	 
	    
	 %>
	<h1>Student update form</h1>
	<form action="updatestudent" method="post">
	<input type="hidden" name="id" value="<%= id %>" >
	<h1>Enter new name<input type="text" name="name" value="<%=student.getName() %>"></h1>
	<h1>Enter new age<input type="text" name="age" value="<%=student.getAge() %>"></h1>
	<h1>Enter new address<input type="text" name="address" value="<%=student.getAddress() %>"></h1>
	<h1>Enter new qualification<input type="text" name="qualification" value="<%=student.getQualification()?"pass":"fail" %>"></h1>
	<input type="submit">
   </form>
   <%
      }
   %>
   
   
</body>
</html>