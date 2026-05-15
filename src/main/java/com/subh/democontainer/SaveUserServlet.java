	package com.subh.democontainer;

import java.io.IOException;
import java.io.PrintWriter;

import com.subh.Entity.User;
import com.subh.dao.UserDAO;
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
@WebServlet("/registeruser")
public class SaveUserServlet extends HttpServlet {
	
	private final UserDAO userdao=UserDAO.getUserDaoObject();
	private final UserAuthenticationUtil authUtill=UserAuthenticationUtil.getAuthenticationObject();
	private final AuthorisationValidUtil autherizeutil=AuthorisationValidUtil.getAuthorisationValidUtilObject();
	

	@Override
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException              
	{
		
//		boolean isLoggedin=authUtill.getCookieAuthenticate(req, res);
		UserResponceObject authorizeresponse=autherizeutil.getAuthorisationCheckByCookies(req, res, AuthorizeRoleEnum.INSERTUSER);
		
		if (!authUtill.getSessionObjectAuthentication(req, res)) {
			RequestDispatcher dispatcher=req.getRequestDispatcher("LoginRequest.html");
			res.getWriter().println("<h1> log in before save user</h1>");
			dispatcher.include(req, res);
			
		}
		else {
			if (!authorizeresponse.isStatus()) {
				RequestDispatcher dispatcher=req.getRequestDispatcher("LoginRequest.html");
				res.setContentType("text/html");
				res.getWriter().println("<h1>"+authorizeresponse.getMessage()+"</h1>");
				dispatcher.include(req, res);
				return;
			}
			
		String role=req.getParameter("role");
		String username=req.getParameter("username");
		String password=req.getParameter("password");
		User user=new User(role,username,password);
		String response=userdao.saveUser(user);
		res.setContentType("text/html");
		PrintWriter pw=res.getWriter();
		pw.println("<h1>"+response+"</h1>");
		
		
		}

	}

}
