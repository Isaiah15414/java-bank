package bank;

public interface AccountInterface {
	String getName();
	int getPin();
	int getTime();
	void setTime(int months);
	double getBalance();
	void setBalance(double balance);
	
	boolean deposit(double value);
	boolean deposit(String file);
	boolean withdraw(double value);
}
