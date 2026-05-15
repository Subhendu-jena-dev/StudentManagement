package com.subh.weblistner;



import com.subh.dao.EntityProxy;
import com.subh.dao.UserDAO;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
@WebListener
public class WebInformationListener implements ServletContextListener {
	private final UserDAO userDao=UserDAO.getUserDaoObject();

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		ServletContext context = sce.getServletContext();
		context.setAttribute("appVersion", "2.0.0");
		context.setAttribute("appName", "Student Management");
		context.setAttribute("team", "qsp thunderstorm team");
		System.out.println("App info initialised");
		String superadminresponse=userDao.addSuperAdmin();
		System.out.println(superadminresponse);
	}
	
	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		System.out.println("Context data destroyed");
		EntityProxy.closeConnection();
	}
}
