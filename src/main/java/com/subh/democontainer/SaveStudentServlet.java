package com.subh.democontainer;

import java.io.IOException;
import java.io.PrintWriter;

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

@WebServlet("/savestudent")
public class SaveStudentServlet extends HttpServlet {
	
	private final StudentDAO studentdao=StudentDAO.getStudentDaoObject();
	private final UserAuthenticationUtil authUtil=UserAuthenticationUtil.getAuthenticationObject();
	private final AuthorisationValidUtil autherizeUtil=AuthorisationValidUtil.getAuthorisationValidUtilObject();

	@Override
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
//		System.out.println("First request mapped");
		
//		boolean isLoggedin=authUtil.getCookieAuthenticate(req, res);
		
		UserResponceObject authorizeresponse=autherizeUtil.getAuthorisationCheckByCookies(req, res, AuthorizeRoleEnum.INSERTSTUDENT);

		
		if(!authUtil.getCookieAuthenticate(req, res)) {
			
			RequestDispatcher dispatcher=req.getRequestDispatcher("LoginRequest.html");
			dispatcher.forward(req, res);
			return;
		}
		
		else {
			try {
				if (!authorizeresponse.isStatus()) {
					RequestDispatcher dispatcher=req.getRequestDispatcher("LoginRequest.html");
					res.setContentType("text/html");
					res.getWriter().println("<h1>"+authorizeresponse.getMessage()+"</h1>");
					dispatcher.include(req, res);
					return;
				}
				String name = req.getParameter("sname");
				Integer age = Integer.parseInt(req.getParameter("age"));
				
				Boolean qualification = Boolean.parseBoolean(req.getParameter("qualification"));
				String address = req.getParameter("address");
//				System.out.println(name + "\n" + age + "\n" + qualification + "\n" + address + "\n");
				Student student=new Student(name, age, qualification, address);
				String response=studentdao.saveStudent(student);
				System.out.println(response);
				res.setContentType("text/html"); // Set content type to HTML
				PrintWriter out=res.getWriter();
				out.println("<h2>"+response+"</h2>");
			} catch (Exception e) {
//				System.out.println("Catch executed");
				RequestDispatcher dispatcher=req.getRequestDispatcher("exception");
				dispatcher.forward(req, res);
			}
		}
		
	}

}