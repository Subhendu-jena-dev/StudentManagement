package com.subh.democontainer;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/exception")
public class ExceptionHandlerServlet extends GenericServlet {
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		System.out.println("Exception handled");
		ServletContext context=getServletContext();
		String appversion=(String)context.getAttribute("appVersion");
		String appname=(String)context.getAttribute("appName");
		String appteam=(String)context.getAttribute("team");
		
		
		
//		System.out.println("hello "+appversion+"  "+appname+"  "+appteam);
		res.setContentType("text/html"); // Set content type to HTML
		PrintWriter pw=res.getWriter();
		pw.println("<h2>Internal problem Created ,issue is going to fix soon</h2>");
		pw.println("<h1> "+appname+" "+appversion+" "+appteam+"</h1>");
		
	}
}