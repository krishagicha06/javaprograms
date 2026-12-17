import java.util.Scanner;
class Student{
	String name;
	int roll;
	
	Student(String name,int roll){
		this.name=name;
		this.roll=roll;
	}
	public void display(){
		System.out.println(this.name+"-"+this.roll);
	}
}
class ArrayStudent{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter n: ");
		int n = sc.nextInt();
		
		Student a[] = new Student[n];
		String b = sc.nextLine();
		for(int i=0;i<n;i++){
			System.out.println("enter name : ");
			String name = sc.nextLine();
			
			System.out.println("enter roll : ");
			int roll = sc.nextInt();
			String c = sc.nextLine();

			a[i]=new Student(name,roll);
			a[i].display();
		}
	}
}