package com.tka.test;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class GetByIds {

	public static void main(String[] args) {
		
		SessionFactory sf = HibernateConfig.getSessionFactory();
		
		Session session = sf.openSession();
		
		List<BankAccount> accounts = session.byMultipleIds(BankAccount.class).multiLoad(2,3,1,5);
		
		for (BankAccount bankAccount : accounts) {
			if(bankAccount!=null) {
				bankAccount.display();
			}
			
		}

	}

}
