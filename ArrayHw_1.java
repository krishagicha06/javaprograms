/*Check whether a given value exists in the array.*/
import java.util.Scanner;

class Operations{
	public void max(int[] numbers){
		int max1 = numbers[0];
		int max2 = numbers[0];
		int i;
		for(i=0;i<numbers.length;i++){
			if(numbers[i]>max1){
				max2=max1;
				max1=numbers[i];
			}
		}
		System.out.println("max is : "+max1);
		System.out.println("2nd max is : "+max2);

		
	}
	
	public void min(int[] numbers){
		int min = numbers[0];
		int i;
		for(i=0;i<numbers.length;i++){
			if(numbers[i]<min){
				min=numbers[i];
			}
		}
		System.out.println("min is : "+min);
	}

	public void duplicate(int[] numbers){
	for(int i=0;i<numbers.length;i++){
		for(int j=i+1;j<numbers.length;j++){
			if(numbers[i]==numbers[j]){
				System.out.println("duplicate numbers are : "+numbers[i]);
				break;
			}
		}
	}
}
	public void evenoddCount(int[] numbers){
	  int countEven=0,countOdd=0;
	  for(int i=0;i<numbers.length;i++){
		  if(numbers[i]%2==0){
			  countEven++;
		  }
		  else{
			  countOdd++;
			}
		}
	  System.out.println("even numbers are: "+countEven);
	  System.out.println("odd numbers are: "+countOdd);

	}
	public void removeDuplicate(int[] numbers){
		int n=numbers.length;
		for(int i=0;i<n;i++){
		for(int j=i+1;j<n;j++){
			if(numbers[i]==numbers[j]){
				for(int k=j;k<n-1;k++){
					numbers[k]=numbers[k+1];
				}
				
				n--;
				j--;
				
			}
		}
	}
	System.out.println("updated array");

	for(int i=0;i<n;i++){
		System.out.println(numbers[i]);
	}
	}
}

class ArrayHw_1{
	public static void main(String[] args){
		Operations o1 = new Operations();

		int flag=0;
		int index=-1;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size of array");
		int size= sc.nextInt();
		int numbers[];
		numbers = new int[size];
		System.out.println("enter elements: ");
		for(int i=0;i<size;i++){
			numbers[i] = sc.nextInt();
		}
		System.out.println("enter element to search : ");
		int x = sc.nextInt();

		for(int i=0;i<size;i++){
			if(numbers[i]==x){
				flag = 1;
				index=i;
				break;
			}
		}
		if(flag ==1){
			System.out.println("element found...at index :"+index);
		}
		else{
			System.out.println("element not found...");	
		
	}
		o1.max(numbers);
		o1.min(numbers);
		o1.duplicate(numbers);
		o1.evenoddCount(numbers);
		o1.removeDuplicate(numbers);

  }
}
