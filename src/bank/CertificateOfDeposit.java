package bank;

public class CertificateOfDeposit extends SavingsAccount {
	int termLength;
	
	public CertificateOfDeposit(String name, int ssn, double balance) {
		super(name, ssn, balance);
		setInterestRate(0.05);
		termLength = 6;
	}
	
	public String toString() {
		return "";
	}
}
