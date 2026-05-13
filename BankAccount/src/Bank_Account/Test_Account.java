package Bank_Account;

public class Test_Account {
	public static void main(String[] args) {
		CheckingAccount member1 = new CheckingAccount(10);
		
		member1.setFirstName("Jane");
		member1.setLastName("Doe");
		member1.setAccountID(123456);
		
		member1.deposit(400);
		member1.processWithdrawl(405);
		
		member1.displayAccount();
		
	}
	
}
