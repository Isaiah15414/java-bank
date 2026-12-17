package bank;

public class ReleaseTests {
	public void depositCheck() {
		Bank bank = new Bank();
		bank.makeAccount("Isaiah", 1234, 500.0, "cd");
		
		Account account = bank.getAccount(1234, "cd");
		
		account.deposit("check.txt");
		System.out.println(account);
	}
	
	public void withdrawCD() {
		Bank bank = new Bank();
		bank.makeAccount("Isaiah", 1234, 500.0, "cd");
		
		Account account = bank.getAccount(1234, "cd");
		
		account.withdraw(100);
		account.withdraw(100);
		account.passTime(12);
		account.withdraw(100);
		
		System.out.println(account);
	}
	
	public void withdrawalFee() {
		Bank bank = new Bank();
		
		bank.makeAccount("Alexis", 9090, 1000, "checking");
		bank.makeAccount("Bob", 5678, 1000, "savings");
		bank.makeAccount("Isaiah", 1234, 1000, "cd");
		
		Account account1 = bank.getAccount(9090, "checking");
		Account account2 = bank.getAccount(5678, "savings");
		Account account3 = bank.getAccount(1234, "cd");
		
		account1.withdraw(250);
		System.out.println("Account 1 balance: " + account1.getBalance());
		account2.withdraw(250);
		System.out.println("Account 2 balance: " + account2.getBalance());
		account3.withdraw(250);
		System.out.println("Account 3 balance: " + account3.getBalance());
	}
}
