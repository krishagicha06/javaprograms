import java.util.Scanner;
class Matrix{
	 int m;
	 int n;
	int a[][];
	Scanner sc = new Scanner(System.in);
	public int[][] create(){
		System.out.println("enter no. of rows and columns for sqaure matrix: ");
		m = sc.nextInt();
		n = sc.nextInt();

		a=new int[m][n];
		for(int i=0;i<m;i++){
			for(int j =0; j<n;j++){
				a[i][j]= sc.nextInt();
			}
		}
	return a;		
	}
	public void display(){
		for(int i=0;i<m;i++){
			for(int j =0; j<n;j++){
				System.out.print(a[i][j]+"\t");
			}
			System.out.println();
		}
	}
	public static void  add(Matrix m1, Matrix m2){
		
		
		int c[][]= new int [m1.m][m1.n];
		for(int i =0; i<m1.m;i++){
			for(int j = 0; j<m1.n;j++){
				c[i][j]=m1.a[i][j] + m2.a[i][j];
			}
		}
			for(int i=0;i<m1.m;i++){
			for(int j =0; j<m1.n;j++){
				System.out.print(c[i][j]+"\t");
			}
			System.out.println();
		}
		
		
	}
}

class MatrixAdd{
	public static void main(String[] args){
		Matrix m1 = new Matrix();
		m1.create();
		Matrix m2 = new Matrix();
		m2.create();
		m1.display();
		m2.display();
		if(m1.m==m2.m && m1.n==m2.n){
			Matrix.add(m1,m2);
		}
		else{
			System.out.println("addition not possible ");

		}
		
		

	}
}