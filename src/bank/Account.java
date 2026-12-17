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
	
	public double deposit(double value) {
		return 0;
	}

	public double deposit(int pin, double value) {
		return 0;
	}

	public double deposit(String checkFile) {
		return 0;
	}

	public double withdraw(double value) {
		return 0;
	}
}
