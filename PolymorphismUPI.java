//wajp to create class payment app create 2 more classes paytm and google pay that extends payment app class 
//implement a method makePayment use polymorphism
import java.util.Scanner;
class Payment{
	public void makePayment(){
		System.out.println("payment failed");
	}
}
class Paytm extends Payment{
	public void makePayment(){
	System.out.println("paytm is doing payment");
	}
}
class GooglePay extends Payment{
	public void makePayment(){
		System.out.println("gpay is doing payment");
	}
}
class PolymorphismUPI{
	public static void main(String[] args){
		Payment ref= new Payment();
		Paytm p1 = new Paytm();
		GooglePay g1 = new GooglePay();
		Scanner sc = new Scanner(System.in);
		System.out.println("1.paytm 2.gpay");
		int option = sc.nextInt();
		switch(option){
			case 1: ref = p1;
			break;
			case 2: ref = g1;
			break;
			//default: 
			//ref = g1;
		}
		ref.makePayment();
		
	}
}