//wajp to take input of strings from user sort them in ascending order use bubble sort
import java.util.Scanner;
class StringSort{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter 5 strings");
		String[] arr = new String[5];
		for(int i=0;i<5;i++){
			arr[i] = sc.nextLine();
		}
		for(int i=0;i<5;i++){
			System.out.println(arr[i]);
		}
		
		
		
		
		int swap = 0;
		String temp;
		for(int i = 0;i<4;i++){
			
			for(int j = 0;j<4-i;j++){
				if(arr[j].compareTo(arr[j+1])>0){
					temp = arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					swap = 1;
				}
				
			}
			if(swap==0){
				break;
			}
		}
		for(int i=0;i<5;i++){
			System.out.println(arr[i]);
		}
		
	}
}
