package bank;

public class CheckingAccount extends Account {
	
	public CheckingAccount(String name, int pin, double balance) {
		super(name, pin, balance);
		setWithdrawalFee(0);
	}
	
	public String toString() {
		return "Checking: " + super.toString();
	}
}
