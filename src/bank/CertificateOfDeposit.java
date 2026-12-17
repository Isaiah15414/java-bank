package bank;

public class CertificateOfDeposit extends SavingsAccount {
	private int termLength;
	
	public CertificateOfDeposit(String name, int pin, double balance) {
		super(name, pin, balance);
		setInterestRate(0.05);
		setWithdrawalLimit(1);
		termLength = 6;
	}
	
	@Override
	public boolean withdraw(double value) {
		if (getTime() < termLength) {
			return super.withdraw(value);
		}
		System.out.println("You can only withdraw once per term. Your term will end in " + (termLength - getTime()) + " month(s).");
		return false;
	}
	
	@Override
	public void passTime(int months) {
		int currentWithdrawals = getWithdrawals();
		super.passTime(months);
		// Set time in intervals of the term length to accurately track valid withdrawals
		setTime(getTime() % termLength);
		if (months >= termLength) {
			// Withdrawals automatically reset in superclass
			System.out.println("Your CD term has renewed. You can withdraw money.");
		} else {
			setWithdrawals(currentWithdrawals);
		}
	}
	
	public String toString() {
		return "";
	}
}
