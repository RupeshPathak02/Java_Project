package com.tka.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.tka.dao.BankAccountDao;
import com.tka.entity.BankAccount;

public class BankAccountService {
	
	BankAccountDao dao=new BankAccountDao();
	Scanner scanner=new Scanner(System.in);
	
	public String createAccount(BankAccount account) {
		String msg = dao.createAccount(account);
		return msg;
		
	}
	
	public List<BankAccount> showAllAccount(){
		List<BankAccount> list = dao.showAllAccount();
		return list;
		
	}
	
	public String deleteAccount(int id) {
		String msg = dao.deleteAccount(id);
		return msg;
		
	}
	
	
	public String updateAccount(BankAccount account) {
		return null;
		
	}
	
	public List<BankAccount> getByIds(){
		System.out.println("Todata IDS");
		int totalIds=scanner.nextInt();
		List<Integer> ids=new ArrayList<Integer>();
		for(int i=0;i<totalIds;i++) {
			System.out.println("Enter Id ");
			int id=scanner.nextInt();
			ids.add(id);
		}
		
		List<BankAccount> list = dao.getByIds(ids);
		return list;
		
	}
	
	public List<BankAccount> getAllAccount(){
		return null;
		
	}
	
	public List<BankAccount> getAllInASC(String propertyName){
		return null;
	}
	
	public List<BankAccount> pagination(int startFrom, int howMany){
		return null;
	}
	
	public List<BankAccount> getByNameType (String holderName,String accType){
		return null;
		
	}
	
	public List<BankAccount> startWithInitial(char initial){
		return null;
		
	}
	
	public List<Object[]> getNameBalance() {
		return null;
		
	}
	
	public List<BankAccount> maxBalanceAccount(){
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
