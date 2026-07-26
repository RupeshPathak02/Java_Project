package com.tka.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tka.entity.BankAccount;

public class HibernateConfig {
	
	public static SessionFactory getSessionFactory(){
		
		Configuration configuration=new Configuration();
		configuration.configure();
		configuration.addAnnotatedClass(BankAccount.class);
		
		SessionFactory sf = configuration.buildSessionFactory();
		
		return sf;
		
	}

}
