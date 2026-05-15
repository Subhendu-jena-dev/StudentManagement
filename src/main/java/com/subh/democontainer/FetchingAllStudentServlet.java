package com.subh.democontainer;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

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
@WebServlet("/fetchallstudent")
public class FetchingAllStudentServlet extends HttpServlet {
	private final UserAuthenticationUtil authUtill = UserAuthenticationUtil.getAuthenticationObject();
	private final AuthorisationValidUtil autherizeutil = AuthorisationValidUtil.getAuthorisationValidUtilObject();
    private final StudentDAO studentdao=StudentDAO.getStudentDaoObject();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		if (!authUtill.getCookieAuthenticate(req, resp)) {

			RequestDispatcher dispatcher = req.getRequestDispatcher("LoginRequest.html");
			resp.setContentType("text/html");
			resp.getWriter().println("login first");
			dispatcher.include(req, resp);
			return;
		}
		UserResponceObject authorizeresponse = autherizeutil.getAuthorisationCheckByCookies(req, resp,
				AuthorizeRoleEnum.FETCHSTUDENT);
		if (!authorizeresponse.isStatus()) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("LoginRequest.html");
			resp.setContentType("text/html");
			resp.getWriter().println("<h1>" + authorizeresponse.getMessage() + "</h1>");
			dispatcher.include(req, resp);
			return;
		}
		List<Student> students=studentdao.getAllStudent();
		if(students.isEmpty()) {resp.setContentType("text/html");
		resp.getWriter().println("<h1> No student present in data base</h1>");
		return;
		}
		Iterator<Student> studentIterator=students.iterator();
		
		while (studentIterator.hasNext()) {
			Student student=studentIterator.next();
			String response= "id:"+student.getId()+",Name :"+student.getName()+",age: "+ student.getAge()+"address="+student.getAddress()+" ,qualification: "+(student.getQualification()?"pass":"fail");
			resp.setContentType("text/html");
			resp.getWriter().println("<h1>"+response+"</h1>");
			
		}
	}

}
