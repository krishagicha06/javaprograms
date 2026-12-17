class Ssc_student{
	int roll;
	String name;
	double sscPercentage;
	Ssc_student(String name,int roll,double sscPercentage){
		this.name=name;
		this.roll=roll;
		this.sscPercentage=sscPercentage;
	}
	Ssc_student(){
		//this.name="krish";
		//this.roll=31;
		//this.sscPercentage=35;
		this(null,31,35);
	}
	
	public void display(){
		System.out.println(name);
		System.out.println(roll);
		System.out.println(sscPercentage);
		
	}
}
class Sciencestudent extends Ssc_student{
	int cetmarks;
	Sciencestudent(String name,int roll,double sscPercentage,int cetmarks){
		super(name,roll,sscPercentage);
		this.cetmarks=cetmarks;
	}
	Sciencestudent(){
		super();
		this.cetmarks=40;
	}
	public void display(){
		super.display();
		System.out.println(cetmarks);
	}
}
class EngineeringStudent extends Sciencestudent{
	int cMarks;
	EngineeringStudent(String name,int roll,double sscPercentage,int cetmarks,int cMarks){
		super(name,roll,sscPercentage,cetmarks);
		this.cMarks=cMarks;
	}
	EngineeringStudent(){
		super();
		this.cMarks=60;
	}
	public void display(){
		super.display();
		System.out.println(cMarks);
	}
}
class MultiLevelInheritance{
	public static void main(String[] args){
		Ssc_student s1 = new Ssc_student();
		s1.display();
		Sciencestudent s2 = new Sciencestudent();
		s2.display();
		EngineeringStudent e1 = new EngineeringStudent();
		e1.display();
	}
}
