package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class CreateAccount {

	public static void main(String[] args) {
		
	BankAccount account=new BankAccount("10007", "Ramesh",10000, "CURRENT", "2025-09-24", "Warje", "SBIN0001");
	
	SessionFactory sf = HibernateConfig.getSessionFactory();
	
	Session session = sf.openSession();
	
	Transaction tr = session.beginTransaction();
	session.save(account);
	tr.commit();
	
	System.out.println("Account Created Successfully !!");
	
	
	}

}
