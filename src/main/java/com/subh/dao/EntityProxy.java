package com.subh.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public  abstract class EntityProxy {
	private static final EntityManagerFactory factory=Persistence.createEntityManagerFactory("hari");
	private static final EntityManager manager=factory .createEntityManager();
	private static final EntityTransaction transaction=manager.getTransaction();

	public final EntityManager getEntityManager() {
		return manager;
	}
	public final EntityManager getuniqueEntityManager() {
		return factory.createEntityManager();
	}
	
	   protected void closeuniqueEntityManager(EntityManager em) {
	        if (em.isOpen()) em.close();
	    }
	   
	public final EntityTransaction getTransaction() {
		return transaction;
	}
	

	public static final void closeConnection() {
		
	   manager.close();
	   factory.close();
	   System.out.println("connection with data source closed");
	}

}
