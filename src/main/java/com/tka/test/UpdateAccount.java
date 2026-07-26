package com.tka.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class UpdateAccount {

	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();

		BankAccount account = new BankAccount(3, "10003", "Amol", 500, "SAVING", "2025-09-24", "Warje", "SBIN0001");

		Transaction tr = session.beginTransaction();
		session.update(account);
		tr.commit();

	}

}
