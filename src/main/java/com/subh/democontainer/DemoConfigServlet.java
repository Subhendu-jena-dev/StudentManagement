package com.subh.democontainer;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = "/servletconfig",
              initParams = {
            		  @WebInitParam(name="developer",value = "Rakesh"),
            		  @WebInitParam(name="date",value = "17-09-2025")
              })

public class DemoConfigServlet extends GenericServlet{
	String dev;
	String date;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		
		super.init(config);
		this.dev=config.getInitParameter("developer");
		this.date=config.getInitParameter("date");
	}
	
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
	
		PrintWriter pw=res.getWriter();
		pw.println("<h1>"+this.dev+"</br>"+this.date+"</h1>");
	}

}
