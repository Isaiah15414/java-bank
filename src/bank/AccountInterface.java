package bank;

public interface AccountInterface {
	String getName();
	int getPin();
	int getTime();
	double getBalance();
	
	double deposit(double value);
	double deposit(int pin, double value);
	double deposit(String checkFile);
	double withdraw(double value);
}
