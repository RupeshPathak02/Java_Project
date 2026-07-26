package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class DeleteAccount {

	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();

		Session session = sf.openSession();

		BankAccount bankAccount = session.get(BankAccount.class, 1);

		Transaction tr = session.beginTransaction();
		session.delete(bankAccount);
		tr.commit();
	}

}
