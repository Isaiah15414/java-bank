package bank;

public class PublicTests {
	public void createAccounts() {
		Bank bank = new Bank();
		
		bank.makeAccount("Alexis", 9090, 100.0, "checking");
		bank.makeAccount("Bob", 5678, 250.0, "savings");
		bank.makeAccount("Isaiah", 1234, 500.0, "cd");
		
		System.out.println(bank);
	}
	
	public void passTime() {
		Bank bank = new Bank();
		bank.makeAccount("Alexis", 9090, 100.0, "checking");
		
		Account account = bank.getAccount(9090, "checking");
		System.out.println(account.getBalance());
		
		bank.passTime(5);
		
		System.out.println(account.getBalance());
	}
	
	public void depositAndWithdraw() {
		Bank bank = new Bank();
		bank.makeAccount("Isaiah", 1234, 500.0, "cd");
		
		Account account = bank.getAccount(1234, "cd");
		System.out.println(account);
		
		account.deposit(100);
		System.out.println(account);
		
		account.withdraw(334);
		System.out.println(account);
	}
}
