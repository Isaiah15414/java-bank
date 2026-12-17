package bank;

public interface AccountInterface {
	String getName();
	int getPin();
	int getTime();
	double getBalance();
	
	boolean deposit(double value);
	boolean deposit(String file);
	boolean withdraw(double value);
}
