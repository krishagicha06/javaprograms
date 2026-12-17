//Calculate and display the sum of each row.
import java.util.Scanner;	
class Matrix{
	int m,n,i,j;
	int a[][];
	

	public void  create(){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter no. of rows and columns for sqaure matrix: ");
		m = sc.nextInt();
		n = sc.nextInt();
		a=new int[m][n];
		for(int i=0;i<m;i++){
			for(int j =0; j<n;j++){
				a[i][j]= sc.nextInt();
			}
		}
		for(int i=0;i<m;i++){
			for(int j =0; j<n;j++){
				System.out.print(a[i][j]+"\t");
			}
			System.out.println();
			}
		}
	public void sumRow(){
		for(int i=0;i<m;i++){
			int sum=0;
			for(int j=0;j<n;j++){
				sum=sum+a[i][j];
			}
			System.out.println("sum of row"+i+"is "+sum);
		}
	}
	public void transpose(){
		for(int i=0;i<n;i++){
			for(int j =0; j<m;j++){
				System.out.print(a[j][i]+"\t");
			}
			System.out.println();
			}
	}
	public void diagonalSum(){
		int sum1=0;
		int sum2=0;
		if(m==n){
			for(i=0;i<m;i++){
				for(j=0;j<n;j++){
					if(i==j){
						sum1=sum1+a[i][j];
					}
					if(i+j==m-1){
						sum2=sum2+a[i][j];
					}
				}
			}
			System.out.println("primary diagonal sum is = "+sum1);
			System.out.println("secondary diagonal sum is = "+sum2);
		}
		else{
			System.out.println("given matrix is not a sqaure matrix so diagonalSum is not possible");

		}
		
	}
	public void is_identity(){
		int flag1=0;
		int flag2=0;
		for(i=0;i<m;i++){
			for(j=0;j<n;j++){
				if(i==j){
					if(a[i][j]==1){
						flag1=1;
					}
				}
				else{
					if(a[i][j]==0){
						flag2=1;
					}
				}
			}
		}
		if(flag1*flag2==1){
			System.out.println("given matrix is identity matrix");
		}
		else{
			System.out.println("given matrix is not an identity matrix");

		}
	}
	public void clockwisePrint(){
		for(j=0;j<n;j++){
				System.out.println(a[0][j]);
			}
		for(i=1;i<m;i++){
			System.out.println(a[i][n-1]);
		}
		for(j=n-1;j>=0;j--){
			System.out.println(a[m-1][j]);
		}
		for(i=m-1;i>0;i--){
			System.out.println(a[i][0]);

		}
		 
	}
}

class MatrixHw{
	public static void main(String[] args){
	Matrix m1 = new Matrix();
	m1.create();
	m1.sumRow();
	m1.transpose();
	m1.diagonalSum();
	m1.is_identity();
	m1.clockwisePrint();
	   
	}
}