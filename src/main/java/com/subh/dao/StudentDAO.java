package com.subh.dao;

import java.util.List;

import com.subh.Entity.Student;
import com.subh.Entity.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;

public final class StudentDAO extends EntityProxy  {
	private final static StudentDAO studentdao=new StudentDAO();
	private StudentDAO() {
		
	}
	  public static StudentDAO getStudentDaoObject() {
		return studentdao;
	}
	
	public String saveStudent (Student student) {

		EntityManager em = super.getuniqueEntityManager();
	    EntityTransaction tx = em.getTransaction();

	    try {
	        tx.begin();
	        if (student != null) {
	            em.persist(student);
	        }
	        tx.commit();
	       
	    } catch (Exception e) {
	        if (tx.isActive()) tx.rollback();
	        e.printStackTrace();
	        throw e;
	    } finally {
	        super.closeuniqueEntityManager(em);
	    }
	    return "Student saved";
	}
		
	
	
	public Student getSingleStudent(Integer id) {
		return super.getEntityManager().find(Student.class, id);
		
	}
	
	public List<Student>getAllStudent(){
		Query query=super.getEntityManager().createQuery("select s from Student s");
		List<Student> students=query.getResultList();
		return students;
	}
	
	public void updateStudent(Student student) {

		EntityManager em = super.getuniqueEntityManager();
	    EntityTransaction tx = em.getTransaction();

	    try {
	        tx.begin();
	        if (student != null) {
	            em.merge(student);    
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
	public void deleteStudent(Integer id) {
		EntityManager em = super.getuniqueEntityManager();
	    EntityTransaction tx = em.getTransaction();
	    try {
	        tx.begin();
	        Student student = em.find(Student.class, id);
	        if (student != null) {
	            em.remove(student);
	            System.out.println("student  deleted successfully with id : " + id);
	        } else {
	            System.out.println("No student found with ID: " + id);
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
