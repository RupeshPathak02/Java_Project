package com.tka.test;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class HqlEx2 {

	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();

		String hql = "from BankAccount where balance>500";

		Query<BankAccount> query = session.createQuery(hql);

		List<BankAccount> list = query.list();

		for (BankAccount bankAccount : list) {
			bankAccount.display();
		}

	}

}
