package com.subh.democontainer;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogOutServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//invalidate session
		HttpSession session=req.getSession();
		session.invalidate();
		
		
		//destroy cookies
		Cookie[] cookies=req.getCookies();
		if (cookies!=null) {
			for (Cookie cook:cookies) {
				cook.setMaxAge(0);
				cook.setPath("/");
				resp.addCookie(cook);
				
			}
		}
		RequestDispatcher dispatcher=req.getRequestDispatcher("LoginRequest.html");
		resp.setContentType("text/html");
		resp.getWriter().println("<h1>Logged out sucessfully<h1>");
		dispatcher.include(req, resp);
	}
}
