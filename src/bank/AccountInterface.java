package bank;

public interface AccountInterface {
	String getName();
	int getPin();
	int getTime();
	double getBalance();
	
	boolean deposit(double value);
	boolean deposit(String checkFile);
	boolean withdraw(double value);
}
