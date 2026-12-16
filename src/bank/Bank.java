package bank;

import java.util.ArrayList;

public class Bank {
	private ArrayList<Account> accounts;
	
	public Bank() {
		accounts = new ArrayList<Account>();
	}
	
	public void makeAccount(String name, int ssn) {
		makeAccount(name, ssn, 0);
	}
	
	public void makeAccount(String name, int ssn, double balance) {
		Account account = new Account(name, ssn, balance);
		accounts.add(account);
	}
}
