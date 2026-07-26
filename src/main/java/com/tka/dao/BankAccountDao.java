package com.tka.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class BankAccountDao {
	SessionFactory sf = HibernateConfig.getSessionFactory();

	public String createAccount(BankAccount account) {
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		session.save(account);
		tr.commit();
		session.close();
		return "Account Created ";

	}

	public List<BankAccount> showAllAccount() {
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		List<BankAccount> list = criteria.list();
		session.close();
		return list;

	}

	public String deleteAccount(int id) {
		Session session = sf.openSession();

		BankAccount bankAccount = session.get(BankAccount.class, id);
		
		if(bankAccount!=null) {
			Transaction tr = session.beginTransaction();
			session.delete(bankAccount);
			tr.commit();
			return "Account Deleted ";
		}else {
			return "Account Not Exist with ID : "+id;
		}

		

	}

	public String updateAccount(BankAccount account) {
		return null;

	}

	public List<BankAccount> getByIds(List<Integer> ids) {
		
		Session session = sf.openSession();
		
		List<BankAccount> list = session.byMultipleIds(BankAccount.class).multiLoad(ids);
		return list;

	}

	public List<BankAccount> getAllAccount() {
		return null;

	}

	public List<BankAccount> getAllInASC(String propertyName) {
		return null;
	}

	public List<BankAccount> pagination(int startFrom, int howMany) {
		return null;
	}

	public List<BankAccount> getByNameType(String holderName, String accType) {
		return null;

	}

	public List<BankAccount> startWithInitial(char initial) {
		return null;

	}

	public List<Object[]> getNameBalance() {
		return null;

	}

	public List<BankAccount> maxBalanceAccount() {
		return null;

	}

	public List<BankAccount> getAllAccountsHQL() {
		return null;

	}

	public List<BankAccount> getAccountsWithBalanceGreaterThan(double balance) {
		return null;

	}

	public double aggregateEx() {
		return 0;

	}

}
