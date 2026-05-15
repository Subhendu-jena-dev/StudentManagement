package com.subh.democontainer;

import java.io.IOException;
import java.io.PrintWriter;

import com.subh.util.UserAuthenticationUtil;
import com.subh.util.UserResponceObject;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private final UserAuthenticationUtil authobject=UserAuthenticationUtil.getAuthenticationObject();
		
//This method is used before cookies introduce it is for generiicServelet	
//	@Override
//	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
//		String username=req.getParameter("username");
//		String password=req.getParameter("password");
//		UserResponceObject loginresponce=authobject.getUserNameAndPasswordAuthenticate(username,                          password);
//		res.setContentType("text/html");
//		PrintWriter pw=res.getWriter();
//		System.out.println(loginresponce.getMessage());
//		pw.println("<h1>"+loginresponce.getMessage()+"</h1>");
//		
//	}
		
	
	
//here we can use service method but here http servelet specific method do get is used	
	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserResponceObject loginresponce=authobject.getUserNameAndPasswordAuthenticate(req,                          resp);
		 
		if (loginresponce.isStatus()) {
			resp.setContentType("text/html");
			PrintWriter pw=resp.getWriter();
		
			pw.println("<h1>"+loginresponce.getMessage()+"</h1>");
			RequestDispatcher dispatcher=req.getRequestDispatcher("homepage.html");
			dispatcher.include(req, resp);
		}
		else {
			resp.setContentType("text/html");
			PrintWriter pw=resp.getWriter();
		
			pw.println("<h1>"+loginresponce.getMessage()+"</h1>");
			RequestDispatcher dispatcher=req.getRequestDispatcher("LoginRequest.html");
			dispatcher.include(req, resp);
			
		}
			
	}

}
