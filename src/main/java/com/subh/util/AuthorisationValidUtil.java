package com.subh.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AuthorisationValidUtil {
	
	private static final AuthorisationValidUtil autherizeutil=new AuthorisationValidUtil();
	
	private AuthorisationValidUtil() {
		
	}
	public static AuthorisationValidUtil getAuthorisationValidUtilObject() {
		return autherizeutil;
	}
	
	public UserResponceObject getAuthorisationCheckByCookies(HttpServletRequest req,HttpServletResponse res,AuthorizeRoleEnum task) {
		String []roles=task.getActionRoles();
		String loggedinrole="random";
		Cookie []cookies=req.getCookies();
		if(cookies==null) {
			return new UserResponceObject(false,"unable to fetch user");
		}
		for (Cookie cook:cookies) {
			if (cook.getName().equals("role")) {
				loggedinrole=cook.getValue();
				break;
			}			
		}
		for (String role:roles) {
			if (role.equalsIgnoreCase(loggedinrole)) {
				return new UserResponceObject(true,"authorized");
			}
		}
		return new UserResponceObject(false,loggedinrole+"not allowed for"+task.name());
		
	  }
	
	
	
	
	public UserResponceObject getAuthorisationCheckByHttpSession
	(HttpServletRequest req,HttpServletResponse res,AuthorizeRoleEnum task) {
		
		HttpSession session=req.getSession();
		if (session==null) {
			return new UserResponceObject(false, "Unable to feth user role");
		}
		Object logginroleObject=session.getAttribute("role");
		if (logginroleObject==null) {
			return new UserResponceObject(false,"unable to fetch user role");
					
		}
		
		String loggedinrole=(String)logginroleObject;
		String roles[]=task.getActionRoles();
		
		
		for (String role:roles) {
			if (role.equalsIgnoreCase(loggedinrole)) {
				return new UserResponceObject(true,"autherized");
			}
			
		}
		
		return new UserResponceObject(false,loggedinrole+"not allowed for"+task.name());
	}
	

}
