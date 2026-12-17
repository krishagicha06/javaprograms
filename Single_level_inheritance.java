//wajp to implement single level inheritance create class employee-name,salary,display details() that prints emp name and salary .
//and a child class developer-name,salary,programming language,show techstack() that prints the programming language
class Employee{
	private String name;
	private int salary;
	Employee(String name,int salary){
		this.name=name;
		this.salary=salary;
	}
	public void display(){
		System.out.println("name is : "+name);
		System.out.println("salary is : "+salary);
	}
}
class Developer extends Employee{
	private String programming_lang;
	Developer(String name,int salary,String programming_lang){
		super(name,salary);
		this.programming_lang=programming_lang;
	}
	public void show_techstack(){
		System.out.println("your techstack is : "+programming_lang);
	}
}
class Single_level_inheritance{
	public static void main(String[] args){
		Employee e1 = new Employee("krish",25000);
		e1.display();
		Developer d1 = new Developer("krishna",30000,"java");
		d1.show_techstack();
	}
}