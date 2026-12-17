package bank;

import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class Account implements AccountInterface {
	private String name;
	private int pin, timeOpened;	
	private double balance, withdrawalFee;
	
	public Account(String name, int pin, double balance) {
		this.name = name;
		this.pin = pin;
		this.balance = balance;
		setWithdrawalFee(5);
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
	
	public void setTime(int months) {
		timeOpened = months;
	}
	
	public double getBalance() { 
		return balance; 
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public double getWithdrawalFee() {
		return withdrawalFee;
	}
	
	public void setWithdrawalFee(double withdrawalFee) {
		this.withdrawalFee = withdrawalFee;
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

	public boolean deposit(String file) {
		try (Scanner checkReader = new Scanner(new File(file))) {
			String name = checkReader.nextLine();
			if (!name.equalsIgnoreCase(getName())) {
				System.out.println("Check owner does not match account holder.");
				return false;
			}
			if (!checkReader.hasNextDouble()) {
				System.out.println("Check lacks deposit amount.");
				return false;
			}
			return deposit(checkReader.nextDouble());
		} catch (IOException e) {
			System.err.println("Check not found.");
			return false;
		}
	}

	public boolean withdraw(double value) {
		if (balance < value) {
			System.out.println("Account lacks sufficient funds.");
			return false;
		}
		balance -= value + getWithdrawalFee();
		return true;
	}
	
	public void passTime(int months) {
		if (months <= 0) {
			System.out.println("Months must be greater than 0.");
		} else {
			timeOpened += months;
		}
	}
	
	public String toString() {
		return getName() + "\tOpened " + getTime() + " months ago"; 
	}
}
