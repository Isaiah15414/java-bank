package bank;

public class CertificateOfDeposit extends SavingsAccount {
	int termLength;
	
	public CertificateOfDeposit(String name, int pin, double balance) {
		super(name, pin, balance);
		setInterestRate(0.05);
		termLength = 6;
	}
	
	public String toString() {
		return "";
	}
}
