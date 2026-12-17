import java.util.Scanner;
abstract class PaymentMethod{
	double amount;
	/*PaymentMethod(double amount){
		this.amount=amount;
	}*/
	abstract public void pay(double amount);
}
class UPIPayment extends PaymentMethod{
	public void pay(double amount){
		System.out.println("Paid "+amount+" via UPI");
	}
}
class CardPayment extends PaymentMethod{
	public void pay(double amount){
		System.out.println("Paid "+amount+" using Card");
	}
}
class PaymentAbstraction{
	public static void main(String[] args){
		PaymentMethod ref;
		UPIPayment u1 = new UPIPayment();
		CardPayment c1 = new CardPayment();
		Scanner sc = new Scanner(System.in);
		System.out.println("1.UpiPayment  2.CardPayment");
		int option=sc.nextInt();
		switch(option){
			case 1:ref = u1;
			break;
			case 2:ref = c1;
			break;
			default:ref = c1;
			break;
		}
		ref.pay(500);
		
	}
}