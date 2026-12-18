abstract class BankSystem{
	private String accountNumber;
	private String accountHolderName;
	private double balance;
	private double annualInterestRate;
	
	BankSystem(String accountNumber, String accountHolderName, double balance, double annualInterestRate){
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.annualInterestRate = annualInterestRate;
	};
	public double getBalance(){
		return this.balance;
	}
	public double getAnnualInterestRate(){
		return this.annualInterestRate;
	}
	public  void deposit(){
		System.out.println("Deposit");
	};
	public  void withdraw(){
		System.out.println("Withdraw");
	};
	public  void displayAccountDetails(){
		System.out.println("Display Account Details");
	};
	public abstract double calculateInterest();
	
	
}

class SavingAccount extends BankSystem{
	SavingAccount(String accountNumber, String accountHolderName, double balance, double annualInterestRate){
		super(accountNumber,accountHolderName, balance, annualInterestRate);	
	}
	public double calculateInterest(){
		double IN = getBalance()*getAnnualInterestRate()/100.0;
		return IN;
	}
}

class BankAccount{
	public static void main(String... args){
		SavingAccount b1 = new SavingAccount("901","Prabin",100000,2);
		System.out.println("Calculated Interest = "+b1.calculateInterest());
	}
}