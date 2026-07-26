package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class GetAllAccounts {

	public static void main(String[] args) {
		
		SessionFactory sf = HibernateConfig.getSessionFactory();
		
		Session session = sf.openSession();
		
		
		Criteria criteria = session.createCriteria(BankAccount.class);
		
		List<BankAccount> list = criteria.list();
		
		for (BankAccount account : list) {
			account.display();
		}

	}

}
