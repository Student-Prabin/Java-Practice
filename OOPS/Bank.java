import java.util.Scanner;
class Customer{
	private String name, account_number;
	private double balance;
	Customer(String name, String account_number, double balance){
		this.name=name;
		this.account_number=account_number;
		this.balance=balance;
	}
	public String getName(){
		return this.name;
	}
	public String getAccountNumber(){
		return this.account_number;
	}
	public double getBalance(){
		return this.balance;
	}
	public void setName(String name){
		this.name=name;
	}
	public void deposite(String acc, double amount){
		if(acc.equals(this.account_number)){
			if(amount > 0){
				this.balance=this.balance + amount;
				System.out.println("Depostie Successfully amount:"+amount);
			}
			else{
				System.out.println("Aount must be greater than 0");
			}
		}
		else{
			System.out.println("Invalid account number..");
		}
	}
	
	public void withdraw(String acc, double amount){
		if(acc.equals(this.account_number)){
			if(amount <=this.balance){
				this.balance=this.balance - amount;
				System.out.println("Withdraw Successfully amount:"+amount);
			}
			else{
				System.out.println("Insufficient Funds!!..");
			}
		}
		else{
			System.out.println("Invalid account number..");
		}
	}
	
	public void display(){
		System.out.println("Name: "+ this.name);
		System.out.println("Account No: "+ this.account_number);
		System.out.println("Actual Balance: "+ this.balance);
		System.out.println("-----------------------------------------");
		System.out.println();
	}
}
class Bank{
	public static void main(String... args){
		Customer c1=null, c2=null, c3=null, c4=null,c5=null;
		Scanner sc = new Scanner(System.in);
		while(true){
			System.out.println();
			System.out.println("-----------------------------------------");
			System.out.println("1. Registration");
			System.out.println("2. View Profile");
			System.out.println("3. Check Balance");
			System.out.println("4. Deposite");
			System.out.println("5. Withdraw");
			System.out.println("6. Exit");
			System.out.println("-----------------------------------------");
		    System.out.println();
			
			System.out.print("Enter your Choice: ");
			int ch = sc.nextInt();
			sc.nextLine();
			if(ch==1){
				System.out.print("\nEnter Customer Name: ");
			    String name = sc.nextLine();
				
				System.out.print("\nEnter Customer Acc no: ");
			    String acc = sc.nextLine();
				
				System.out.print("\nEnter Customer Initial Balance: ");
			    double balance = sc.nextDouble();

				c1 = new Customer(name,acc, balance);
				System.out.println("\nRegistration Completed... ");
				System.out.println();
			}
			else if (ch==2){
				c1.display();
			}
			else if(ch==3){
				System.out.println("\nCurrent Balance: "+c1.getBalance());
				System.out.println();
			}
			else if(ch==4){
				System.out.print("\nEnter Customer Acc no: ");
			    String acc = sc.nextLine();
				
				System.out.print("\nEnter Customer Initial Balance: ");
			    double balance = sc.nextDouble();
				
				c1.deposite(acc,balance);
				System.out.println();
			}
			else if(ch==5){
				System.out.print("\nEnter Customer Acc no: ");
			    String acc = sc.nextLine();
				
				System.out.print("\nEnter Customer Initial Balance: ");
			    double balance = sc.nextDouble();
				
				c1.withdraw(acc,balance);
				System.out.println();
			}
			else if(ch==6){
				System.out.println("Thanks for using our application...");
				System.exit(0);
			}
			else{
				System.out.println("Invalid Choice.. plz enter valid option..");
			    System.out.println();
			}
		}
	}
}