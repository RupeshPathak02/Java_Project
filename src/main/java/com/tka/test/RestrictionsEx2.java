package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.LogicalExpression;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class RestrictionsEx2 {

	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();

		Session session = sf.openSession();

		Criteria criteria = session.createCriteria(BankAccount.class);


		SimpleExpression like = Restrictions.like("accountHolderName", "R%");
		
		criteria.add(like);

		List<BankAccount> list = criteria.list();

		for (BankAccount bankAccount : list) {
			bankAccount.display();
		}

	}

}
