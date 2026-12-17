//calculate avg of numbers using an array take numbers and n from user.
import java.util.Scanner;
class Array{
	public static void main(String[] args){
		int size,i,sum=0;
		float avg;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of array");
		size = sc.nextInt();
		int numbers[];
		numbers= new int[size];
		System.out.println("enter numbers");
		for(i=0;i<size;i++){
			int num =sc.nextInt();
			numbers[i]=num;
		}
		for(int elem: numbers){   // enhanced for loop;
			sum=sum+elem;
		}
		avg=(float)sum/size;
		System.out.println("avg is : "+avg);
		
	}
}