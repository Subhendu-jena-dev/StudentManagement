package com.subh.dao;



import java.util.List;

import com.subh.Entity.Student;
import com.subh.Entity.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;

public class UserDAO extends EntityProxy{
	private static final UserDAO userdao=new UserDAO();
	
	private UserDAO() {
		
	}
	
	public static UserDAO getUserDaoObject() {
		return userdao;
	}
	
	
	public String saveUser(User user ) {
		super.getTransaction().begin();
		super.getEntityManager().persist(user);
		super.getTransaction().commit();
		return "user saved";
	}
	
	
	public void updateUser(User user) {
		EntityManager em = super.getuniqueEntityManager();
	    EntityTransaction tx = em.getTransaction();

	    try {
	        tx.begin();
	        em.merge(user);	        
	        tx.commit();
	        
	    } catch (Exception e) {
	        if (tx.isActive()) tx.rollback();
	        e.printStackTrace();
	        throw e;
	    } finally {
	        super.closeuniqueEntityManager(em);
	    }
	}
	
	

	

public User getUserByUsername(String name) {
    String hql = "Select u from User u where u.username= :name";
    Query query = super.getEntityManager().createQuery(hql);
    query.setParameter("name", name);

    try {
        Object container = query.getSingleResult();
        return (User) container;
    } catch (NoResultException e) {
        return null;
    } 
}

public User getUserByUserid(Integer id) {
    String hql = "Select u from User u where u.userid= :id";
    EntityManager em=super.getuniqueEntityManager();
    Query query = em.createQuery(hql);
    query.setParameter("id", id);

    try {
        Object container = query.getSingleResult();
        return (User) container;
    } catch (NoResultException e) {
        return null;
    } 
    finally {
		super.closeuniqueEntityManager(em);
	}
}



public List<User> getAllUser() {
	String hql="select u from User u";
	EntityManager em=super.getuniqueEntityManager();
	Query query=em.createQuery(hql);
	List<User> users=query.getResultList();
	super.closeuniqueEntityManager(em);	
	return users;
}


public String addSuperAdmin() {
	String hql="select u from User u";
	Query query=super.getEntityManager().createQuery(hql);
	List<User> users=query.getResultList();
	
	if (users.isEmpty()) {
		User user=new User("superadmin","superadmin@gmail.com","9260");
		super.getTransaction().begin();
		super.getEntityManager().persist(user);
		super.getTransaction().commit();
		return "super admin created";
	}
	return "super admin already exist";
}

public void deleteStudent(String id) {

	EntityManager em = super.getuniqueEntityManager();
    EntityTransaction tx = em.getTransaction();

    try {
        tx.begin();
        User user = em.find(User.class, id);
        if (user != null) {
            em.remove(user);
            System.out.println("user  deleted successfully: " + id);
        } else {
            System.out.println("No user found with ID: " + id);
        }
        tx.commit();
    } catch (Exception e) {
        if (tx.isActive()) tx.rollback();
        e.printStackTrace();
        throw e;
    } finally {
        super.closeuniqueEntityManager(em);
    }
}

}
