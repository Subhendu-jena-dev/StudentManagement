package com.subh.democontainer;

import java.io.IOException;

import com.subh.Entity.Student;
import com.subh.dao.StudentDAO;
import com.subh.util.AuthorisationValidUtil;
import com.subh.util.AuthorizeRoleEnum;
import com.subh.util.UserAuthenticationUtil;
import com.subh.util.UserResponceObject;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updatestudent")
public class UpdateStudentServlet extends HttpServlet {
	private final	UserAuthenticationUtil authutil=UserAuthenticationUtil.getAuthenticationObject();
	private final AuthorisationValidUtil authorisationutil= AuthorisationValidUtil.getAuthorisationValidUtilObject();
	private final StudentDAO studentdao=StudentDAO.getStudentDaoObject();
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		if (!authutil.getCookieAuthenticate(req, resp)) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("LoginRequest.html");
			resp.setContentType("text/html");
			resp.getWriter().println("login first");
			
			dispatcher.include(req, resp);
			return;
		}
		UserResponceObject authorisationresponse= authorisationutil.getAuthorisationCheckByCookies(req, resp, AuthorizeRoleEnum.UPDATESTUDENT);
		if (!authorisationresponse.isStatus()) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("LoginRequest.html");
			resp.setContentType("text/html");
			resp.getWriter().println("<h1>" + authorisationresponse.getMessage() + "</h1>");
			dispatcher.include(req, resp);
			return;
		}
		else {
		Integer id=Integer.parseInt(req.getParameter("id"));
		String name=req.getParameter("name");
		Integer age=Integer.parseInt(req.getParameter("age"));
		String  address=req.getParameter("address");
		String temp=req.getParameter("qualification");
		Boolean qualification=temp.equalsIgnoreCase("pass")||temp.equalsIgnoreCase("true");
		Student student= new Student(id,name,age,qualification,address);
		studentdao.updateStudent(student);
		RequestDispatcher dispatcher=req.getRequestDispatcher("fetchallstudent.jsp");
		dispatcher.forward(req, resp);
		}
	}

}
