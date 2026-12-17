package bank;

public class Account implements AccountInterface {
	private String name;
	private int pin, timeOpened;	
	private double balance, withdrawalFee;
	
	public Account(String name, int pin, double balance) {
		this.name = name;
		this.pin = pin;
		this.balance = balance;
		withdrawalFee = 5;
		timeOpened = 0;
	}
	
	public String getName() {
		return name; 
	}
	
	public int getPin() { 
		return pin; 
	}
	
	public int getTime() { 
		return timeOpened; 
	}
	
	public double getBalance() { 
		return balance; 
	}
	
	public boolean deposit(double value) {
		if (value < 20) {
			System.out.println("Value below minimum deposit of $20.");
			return false;
		}
		if (value > 1000) {
			System.out.println("Value above maximum deposit of $1000");
			return false;
		}
		balance += value;
		return true;
	}

	public boolean deposit(String checkFile) {
		return false;
	}

	public boolean withdraw(double value) {
		if (balance < value) {
			System.out.println("Account lacks sufficient funds.");
			return false;
		}
		balance -= value;
		return true;
	}
}
