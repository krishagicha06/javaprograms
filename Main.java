import java.util.Scanner;

class MaxFinder {
    
    public int findMax(int num1, int num2) {
        if (num1 > num2) {
            return num1;
        } else {
            return num2;
        }
    }
}

public class Main {
    public static void main(String[] args) {
				System.out.println("NAME: TEESHA ANAND KRIPLANI");
		System.out.println("ROLL NO. : 2503089");
		System.out.println("BATCH: C21");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();
		
        MaxFinder finder = new MaxFinder();

        int max = finder.findMax(a, b);

        System.out.println("The maximum number is: " + max);
        
        sc.close();
    }
}