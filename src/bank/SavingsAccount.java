package bank;

public class SavingsAccount extends Account {
	private double interestRate;
	private int withdrawals;
	
	public SavingsAccount(String name, int pin, double balance) {
		super(name, pin, balance);
		setInterestRate(0.01);
		withdrawals = 0;
	}

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
	
	public String toString() {
		return "";
	}
}
