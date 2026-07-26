package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.AggregateProjection;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class Problem1 {
	public static void main(String[] args) {
		SessionFactory sf = HibernateConfig.getSessionFactory();

		Session session = sf.openSession();

		Criteria criteria1 = session.createCriteria(BankAccount.class);
		AggregateProjection ap = Projections.max("balance");
		criteria1.setProjection(ap);

		List<Double> list = criteria1.list();
		double maxBalance = list.get(0);

		Criteria criteria2 = session.createCriteria(BankAccount.class);
		SimpleExpression eq = Restrictions.eq("balance", maxBalance);
		criteria2.add(eq);
		
		List<BankAccount> list2 = criteria2.list();
		
		for (BankAccount bankAccount : list2) {
			bankAccount.display();
		}

	}
}
