//wajp to create an abstract class Employee with fields name,id and an abstract method calculateSalary(),a non abstract
//method display().create 2 subclasses FulltimeEmployee and ParttimeEmployee.each should have its own logic for salary
//calculation use abstraction and polymorphism.
import java.util.Scanner;
abstract class Employee{
	private String name;
	private int id;
	Employee(String name,int id){
		this.name=name;
		this.id=id;
	}
	abstract public void calculateSalary();
	public void display(){
		System.out.println("name is :"+name+"  id is :"+id);
	}
}
class FulltimeEmployee extends Employee{
	FulltimeEmployee(String name,int id){
		super(name,id);
	}
	
	
	public void calculateSalary(){
		System.out.println("your monthly salary is :"+25000);
	}
}
class ParttimeEmployee extends Employee{
	int hours;
	int days;
	ParttimeEmployee(String name,int id,int hours,int days){
		super(name,id);
		this.hours=hours;
		this.days=days;
	}
	
	public void calculateSalary(){
		int salary;
		salary=hours*days*200;
		System.out.println("your monthly salary is :"+salary);
	}
}
class EmpAbstraction{
	public static void main(String[] args){
		Employee ref;
		System.out.println("1.ParttimeEmployee  2.FulltimeEmployee");
		Scanner sc= new Scanner(System.in);
		int option = sc.nextInt();
		switch(option){
			case 1: 							
					System.out.println("enter hours:");
					int hours= sc.nextInt();
					System.out.println("enter days:");
					int days=sc.nextInt();
					ParttimeEmployee p1 = new ParttimeEmployee("krish",07,hours,days);	
					ref = p1;
					
					break;
			case 2: 
					FulltimeEmployee f1= new FulltimeEmployee("teesha",12);
					ref = f1;
					break;
			default: 
					
					ref = p1;
					break;
		}
		ref.calculateSalary();
		ref.display();
		
		
		
	}
}
