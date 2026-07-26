package com.tka.test;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Projection;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.PropertyProjection;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class SpecificColumns {

	public static void main(String[] args) {

		SessionFactory sf = HibernateConfig.getSessionFactory();

		Session session = sf.openSession();

//		Criteria criteria = session.createCriteria(BankAccount.class);
//
//		PropertyProjection accNumber = Projections.property("accountNumber");
//		PropertyProjection holderName = Projections.property("accountHolderName");
//		PropertyProjection balnce = Projections.property("balance");
//		
//		ProjectionList projectionList = Projections.projectionList();
//		projectionList.add(accNumber);
//		projectionList.add(holderName);
//		projectionList.add(balnce);
//		
//	
//		criteria.setProjection(projectionList);

		String hql = "select accountHolderName,balance from BankAccount";
		Query query = session.createQuery(hql);
		List<Object[]> list = query.list();
		//List<Object[]> list = criteria.list();

		for (Object[] obj : list) {

			System.out.print(obj[0] + "\t");
			System.out.println(obj[1] + "\t");
			
		}

	}

}
