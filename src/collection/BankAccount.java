package collection;

public class BankAccount {
	
	
	long accountNumber = 1234567890;
	
	String holderName = "leej";
	
	int accounBalance = 350;
	
	public void getBalance()
	{
		System.out.println("Customer Account Balance "+accounBalance);
	}
	
	public Long getaccountNumber()
	{
		System.out.println("Account number "+accountNumber);
		return accountNumber;
		
	}
	
	public static void main(String[] args) {
		
     BankAccount account = new BankAccount();
     account.getBalance();
     long Customeraccountnumber = account.getaccountNumber();
     System.out.println("Customer Account number "+Customeraccountnumber);
	}

}
