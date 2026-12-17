import java.util.Scanner;
class ExceptionDemo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		/*System.out.println("enter num1: ");
		int a =  sc.nextInt();
		System.out.println("enter num2: ");
		int b =  sc.nextInt();
		try{
			int c = a/b;
			System.out.println(c);
		}
		catch(ArithmeticException ex){
			System.out.println(ex.getMessage());
		}
		System.out.println("division complete....");*/
		
		/*try{
			int num1 = Integer.parseInt(args[0]);
		}
		catch(NumberFormatException ex){            // catch(exception e) this will work bec of polymorphism object child ki fekenge and catch parent ke reference main hoga
			System.out.println(ex.getMessage());
		}
		System.out.println("divi complete....");*/
		int x = 0;
		int y = 0;
		System.out.println((double)x/y);
	}
}