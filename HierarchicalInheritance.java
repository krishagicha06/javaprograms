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
class CommerceStudent extends Ssc_student{
	int ocMarks;
	CommerceStudent(String name,int roll,double sscPercentage,int ocMarks){
		super(name,roll,sscPercentage);
		this.ocMarks=ocMarks;
	}
	CommerceStudent(){
		super();
		this.ocMarks=35;
	}
	public void display(){
		super.display();
		System.out.println(ocMarks);
	}
}
class HierarchicalInheritance{
	public static void main(String[] args){
		Ssc_student s1 = new Ssc_student();
		s1.display();
		Sciencestudent s2 = new Sciencestudent();
		s2.display();
		CommerceStudent c1 = new CommerceStudent();
		c1.display();
	}
}