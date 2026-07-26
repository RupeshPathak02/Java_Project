package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class ShoAccount {

	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		
		Session session = sf.openSession();
		
		BankAccount bankAccount = session.get(BankAccount.class, 1);
		bankAccount.display();

	}

}
