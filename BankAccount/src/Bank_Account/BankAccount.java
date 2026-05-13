package Bank_Account;

public class BankAccount {
	private String firstName;
	private String lastName;
	private int accountID;
	private double balance;
	
	public BankAccount() {
		firstName = "null";
		lastName = "null'";
		accountID = 0;
		balance = 0;
	}
	
	public BankAccount(String firstName, String lastName, int accountID, double balance) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.accountID = accountID;
		this.balance = balance;
	}
	
	public void deposit(double depositAmount) {
		this.balance += depositAmount;
	}
	
	public void withdrawl(double withdrawlAmount) {
		this.balance -= withdrawlAmount;
	}
	
	public String getFirstName() {
		return this.firstName;
	}
	
	public String getLastName() {
		return this.lastName;
	}
	
	public int getAccountID() {
		return this.accountID;
	}
	
	public double getBalance() {
		return this.balance;
	}
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public void setAccountID(int accountID) {
		this.accountID = accountID;
	}
	
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void accountSummary() {
		System.out.println("Name: " + this.firstName + this.lastName + "\n");
		System.out.println("Account ID: " + this.accountID + "\n");
		System.out.println("Balance: $" + this.balance + "\n");
	}
}
