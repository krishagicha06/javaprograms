import java.util.Scanner;
class TwoDarray{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter no. of rows: ");
		int m = sc.nextInt();
		
		
		int a[][]=new int[m][];
		
		for(int i=0;i<m;i++){
			System.out.println("enter no. of columns: ");
			int n = sc.nextInt();
			a[i] = new int[n];
			for(int j =0; j<n;j++){
				a[i][j]= sc.nextInt();
			}
		}
		for(int i=0;i<m;i++){
			for(int j =0; j<a[i].length;j++){
				System.out.print(a[i][j]+"\t");
			}
			System.out.println();
		}


	}
}