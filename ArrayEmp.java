import java.util.Scanner;
class Emp{
	String name;
	int id;
	int salary;
	Scanner sc = new Scanner(System.in);
	
	public void display(){
		System.out.println(this.name+"-"+this.id+"-"+this.salary);
	}
	public void get_details(){
		System.out.println("enter name : ");
		String name = sc.nextLine();
		this.name=name;                            //jiske liye get_details call hua usko fill krna haii...
		System.out.println("enter id : ");
		int id = sc.nextInt();
		this.id=id;
		System.out.println("enter salary : ");
		int salary = sc.nextInt();
		this.salary=salary;

	}
}
class ArrayEmp{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter n: ");
		int n = sc.nextInt();
		
		Emp a[] = new Emp[n];
		String b = sc.nextLine();
		for(int i=0;i<n;i++){
			
			a[i]=new Emp();
			a[i].get_details();
			a[i].display();
		}
	}
}