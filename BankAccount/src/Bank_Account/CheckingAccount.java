package Bank_Account;
public class CheckingAccount extends BankAccount {
	private double interestRate;

	public CheckingAccount(double interestRate) {
		super();
		this.interestRate = interestRate;
	}

	public void processWithdrawl(double amount) {
		if (amount > getBalance()) {
			withdrawl(amount + 30);
			System.out.println("Applied overdraft fee of $30");
		} else {
			withdrawl(amount);
		}
	}
	
	public void displayAccount() {
		this.accountSummary();
		System.out.println("Interest Rate:" + interestRate + "%");
	}
}
