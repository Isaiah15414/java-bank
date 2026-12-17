package bank;

import java.util.ArrayList;

public class Bank {
	private ArrayList<Account> accounts;
	
	public Bank() {
		accounts = new ArrayList<Account>();
	}
	
	public void makeAccount(String name, int pin, double balance, String type) {
		Account account;
		boolean valid = true; // Used instead of else-if so that multiple exceptions can be checked
		
		// Check name input
		if (name == null) {
			valid = false;
			throw new IllegalArgumentException("\nName is null.");
		}
		// Check pin input
		if (pin < 1000 || pin > 9999) {
			valid = false;
			throw new IllegalArgumentException("\n[" + pin + "] is not 4 digits.");
		}
		// Check balance input
		if (balance < 20) {
			valid = false;
			throw new IllegalArgumentException("Minimum balance is $20.");
		}
		if (valid) {
			// Check type input
			switch (type) {
			case "checking":
				account = new CheckingAccount(name, pin, balance);
				break;
			case "savings":
				account = new SavingsAccount(name, pin, balance);
				break;
			case "cd":
				account = new CertificateOfDeposit(name, pin, balance);
				break;
			default:
				throw new IllegalArgumentException("[" + type + "] is not a valid account type.");
			}
			accounts.add(account);
		}
	}
	
	public Account getAccount(int pin, String type) {
		for (Account account : accounts) {
			if (account.getPin() == pin) {
				switch (type) {
				case "checking":
					if (account.getClass() == CheckingAccount.class) {
						return account;
					}
				case "savings":
					if (account.getClass() == SavingsAccount.class) {
						return account;
					}
				case "cd":
					if (account.getClass() == CertificateOfDeposit.class) {
						return account;
					}
				}
			}
		}
		return null;
 	}
	
	public boolean passTime(int months) {
		return passTimeAux(months, accounts, 0);
	}
	
	private boolean passTimeAux(int months, ArrayList<Account> accounts, int index) {
		if (months <= 0) {
			return false;
		}
		if (index >= accounts.size()) {
			return true;
		}
		Account account = accounts.get(index);
		account.passTime(months);
		return passTimeAux(months, accounts, index + 1);
	}
	
	public String toString() {
		String string = "————— Bank —————\n";
		for (Account account : accounts) {
			string += account.toString() + "\n";
		}
		return string;
	}
}
