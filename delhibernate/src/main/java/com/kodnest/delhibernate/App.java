package com.kodnest.delhibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	Scanner scan = new Scanner(System.in);
      
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	
    	Session session = factory.openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	
    	
    	System.out.println("Enter the id to delete");
    	int id = scan.nextInt();
    	@SuppressWarnings("removal")
		Student obj = session.get(Student.class, id);
    	
    	if (obj!=null) {
    		session.remove(obj);
    		System.out.println("Student deleted successfully");
    	}else {
    		System.out.println("Student dosen't exist");
    	}
    	
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
