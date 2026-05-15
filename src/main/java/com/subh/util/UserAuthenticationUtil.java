package com.subh.util;

import com.subh.Entity.User;
import com.subh.dao.UserDAO;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class UserAuthenticationUtil {
	private static final UserAuthenticationUtil userAuthenticationUtil=new UserAuthenticationUtil();
	
	private UserDAO userDAO=UserDAO.getUserDaoObject();
	
	private UserAuthenticationUtil() {
		
	}
	
	public static UserAuthenticationUtil getAuthenticationObject() 
	{
		return userAuthenticationUtil;
	} 
	
	public UserResponceObject getUserNameAndPasswordAuthenticate(HttpServletRequest req, HttpServletResponse resp) {
		String username=req.getParameter("username");
		String password=req.getParameter("password");
		User user=userDAO.getUserByUsername(username);
		if (user==null) {
			return new UserResponceObject(false,"username not found");
		}
		else if (!user.getUserPassword().equals(password)){
			return new UserResponceObject(false,"Wrong password");
			
		}
		
		
		Cookie cookie1=new Cookie("role",user.getUserrole() );
		Cookie cookie2=new Cookie("loginstatus","valid");
		cookie1.setMaxAge(3*60);
		cookie2.setMaxAge(3*60);
		cookie1.setPath("/");
		cookie2.setPath("/");
		resp.addCookie(cookie1);
		resp.addCookie(cookie2);
		//http session object
		HttpSession session=req.getSession();
		session.setMaxInactiveInterval(3*60);
		session.setAttribute("role", user.getUserrole());
		session.setAttribute("loginstatus", "valid");
		
		
		return new UserResponceObject(true,"login sucessful");
	}
	
	public boolean getCookieAuthenticate(HttpServletRequest req,HttpServletResponse resp) {
		Cookie []cookies =req.getCookies();
		if(cookies==null || cookies.length==0) {
			return false;
		}
	   for(Cookie cook:cookies) {
		   String cookiename=cook.getName();
		   String cookievalue=cook.getValue();
		   if (cookiename.equals("loginstatus")&&cookievalue.equals("valid")) {
			return true;
		}
	   }
	return false;
	}
	
	
	public boolean getSessionObjectAuthentication(HttpServletRequest req,HttpServletResponse res) {
		HttpSession session=req.getSession();
		if(session==null) {
			return false;
		}
		Object objectvalidtoken=session.getAttribute("loginstatus");
		if(objectvalidtoken==null) {
			return false;
		}
		String validToken=(String)objectvalidtoken;
		return validToken.equalsIgnoreCase("valid");
	}
	

}
