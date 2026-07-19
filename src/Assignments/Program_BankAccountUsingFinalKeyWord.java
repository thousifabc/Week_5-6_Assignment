package Assignments;

class BankAccount
{
	final String Account_Type="Savings";
	int accountNumber;
	String accountHolderName;
	double balance;
	BankAccount(int accountNumber, String accountHolderName, double balance)
	{
		this.accountNumber=accountNumber;
		this.accountHolderName=accountHolderName;
		this.balance=balance;
	}
	void displayAccountDetails()
	{
		System.out.println("Account_Type: "+Account_Type);
		System.out.println("");
		System.out.println("Account Number: "+accountNumber);
		System.out.println("");
		System.out.println("Account Holder Name: "+accountHolderName);
		System.out.println("");
		System.out.println("Available balance: "+balance);
	}
	
	
}

public class Program_BankAccountUsingFinalKeyWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount b1=new BankAccount(102453,"Rajath",500000);
//		b1.Account_Type="Current";
		b1.displayAccountDetails();
		
		

	}

}
