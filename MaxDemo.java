import java.util.Scanner;



class Operations {
    int getMax(int n1,int n2) {
        if (n1 > n2)
            return n1;
        else
            return n2;
    }
	int getmin(int n1,int n2) {
        if (n1 < n2)
            return n1;
        else
            return n2;
    }
}

public class MaxDemo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        
        

        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        Operations o1 = new Operations();
		int max = o1.getMax(a,b);
		int min = o1.getmin(a,b);
        
        System.out.println("\nMaximum = " + max);
		System.out.println("\nMaximum = " + min);
    }
}
