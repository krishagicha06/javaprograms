/*3. BankDetails

Setup:
Create a base class Account with:

* Fields: accountHolderName, balance
* Method: displayBalance() → prints name and balance

Create subclasses:

* SavingsAccount → adds field interest
* CurrentAccount → adds field limit

Task:
Create objects of both subclasses, assign them to Account references, and call displayBalance().*/
import java.util.Scanner;
abstract class Account{
	String accountHolderName;
	int balance;
	Account(String accountHolderName,int balance){
	this.accountHolderName= accountHolderName;
	this.balance=balance;
}
	abstract public void displayBalance();
}
class SavingsAccount extends Account{
	int interest;
	SavingsAccount(String accountHolderName,int balance,int interest){
	super(accountHolderName,balance);
	this.interest=interest;
	}
	
	public void displayBalance(){
		balance=balance+(interest*balance/100);
		System.out.println("name is: "+accountHolderName+" balance is : "+balance);
	}
}
class CurrentAccount extends Account{
	int limit;
	CurrentAccount(String accountHolderName,int balance,int limit){
	super(accountHolderName,balance);
	this.limit=limit;
	}
	public void displayBalance(){
		System.out.println("name is: "+accountHolderName+" balance is : "+balance+" and limit is :"+limit);
	}
}
class AccountPolymorphism{
	public static void main(String[] args){
		Account ref;
		CurrentAccount c2 = new CurrentAccount("krish3",3000,344);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("1.SavingsAccount  2.CurrentAccount");
		int option=sc.nextInt();
		switch(option){
			case 1:System.out.println("enter interest");
			int interest= sc.nextInt();
			SavingsAccount s1 = new SavingsAccount("krish",20000,interest);
			ref = s1;
			break;
			case 2:System.out.println("enter limit");
			int limit= sc.nextInt();
			CurrentAccount c1 = new CurrentAccount("krish2",30000,limit);
			ref = c1;
			break;
			default:ref = c2;
			break;
		}
		ref.displayBalance();
		
	}
}