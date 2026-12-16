package bank;

public interface AccountInterface {
	String getName();
	int getPin();
	int getTime();
	double getBalance();
	
	double deposit(double value, double total);
	double deposit(int pin, double value, double total);
	double deposit(String check, double total);
	double withdraw(double value, double total);
}
