package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.AggregateProjection;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.Projections;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class AggregateEx {

	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();
		Session session = sf.openSession();

		Criteria criteria = session.createCriteria(BankAccount.class);

		//AggregateProjection agg = Projections.max("balance");
		
		Projection agg = Projections.rowCount();
		criteria.setProjection(agg);
		
		List<Long> list = criteria.list();
		
		double value = list.get(0);
		
		System.out.println(value);
		

	}

}
