package bank;

public class SavingsAccount extends Account {
	private double interestRate;
	private int withdrawals;
	private int withdrawalLimit;
	
	public SavingsAccount(String name, int pin, double balance) {
		super(name, pin, balance);
		setInterestRate(0.01);
		setWithdrawalFee(3);
		withdrawals = 0;
		withdrawalLimit = 5;
	}

	public double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
	
	public int getWithdrawals() {
		return withdrawals;
	}
	
	public void setWithdrawals(int withdrawals) {
		this.withdrawals = withdrawals;
	}
	
	public int getWithdrawalLimit() {
		return withdrawalLimit;
	}
	
	public void setWithdrawalLimit(int limit) {
		withdrawalLimit = limit;
	}
	
	@Override
	public boolean withdraw(double value) {
		if (withdrawals >= withdrawalLimit) {
			System.out.println("Monthly withdrawal limit reached: " + withdrawals);
			return false;
		}
		if (super.withdraw(value)) {;
			withdrawals += 1;
			return true;
		}
		return false;
	}
	
	@Override
	public void passTime(int months) {
		super.passTime(months);
		double interest = getBalance() * getInterestRate() * months;
		if (interest > 0) {
			setBalance(getBalance() + interest);
			System.out.println(""
					+ "Over " + months + " month(s), "
					+ "your balance of " + getName() + " [" + getPin() + "] "
					+ "increased to $" + getBalance() + "!");
		}
		setWithdrawals(0);
	}
	
	public String toString() {
		return "Savings: " + super.toString();
	}
}
