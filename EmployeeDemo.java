class Employee{
	private String name;
	private int salary;
	
	Employee(String name,int salary){
		this.name=name;
		this.salary=salary;
	}
	Employee(){
		this.name= null;             // default constructor   same naam ke 2 function employeeee naam ke
		this.salary=0;
	}
	
	//key should be public so that everybody can access
	public String getName(){
		return this.name;
	}
	public int getSalary(){
		return this.salary;
	}
	public void  setName(String name){
		this.name=name;
	}
	public void setSalary(int salary){
		if(salary>=0){
			this.salary=salary;
		}
	}
	
}
class EmployeeDemo{
	public static void main(String[] args){
		Employee e2= new Employee();         // if you provide your own constructor java will not give its own constructor
		Employee e1= new Employee("teesha",10000);
		//e1.setName("teesha");
		//e1.setSalary(10000);
		System.out.println(e1.getName());
		System.out.println(e1.getSalary());
	}
	
}