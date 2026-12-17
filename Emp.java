//wajp to create class employee that has id,name,salary take input from user 
//and create 3 objects of this class using parameterized constructor
import java.util.Scanner;
class Employee{
	private String name;
	private int salary;
	private int id;
	public String toString(){
		return this.id+"-"+this.name+"-"+this.salary;
	}
	public void readInput(){
		Scanner sc = new Scanner(System.in);
		System.out.println("enter id: ");
		this.id = sc.nextInt();
		sc.nextLine();
		System.out.println("enter name: ");
		this.name = sc.nextLine();
		
		System.out.println("enter salary: ");
		this.salary = sc.nextInt();
		
	}
	
}
class Emp{
	public static void main(String[] args){
		
		Employee e1 = new Employee();
		e1.readInput();
		System.out.println(e1);
		Employee e2 = new Employee();
		e2.readInput();
		System.out.println(e2);
		
		Employee e3 = new Employee();
		e3.readInput();
		System.out.println(e3);
		
	}
}





