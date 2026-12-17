class Ssc_student{
	int roll;
	String name;
	Ssc_student(String name,int roll){
		this.name=name;
		this.roll=roll;
	}
	public void display(){
		System.out.println(name);
		System.out.println(roll);
		
	}
}
class Sciencestudent extends Ssc_student{
	int p,c,m;
	Sciencestudent(String name,int roll,int p,int c,int m){
		super(name,roll);
		this.p=p;
		this.c=c;
		this.m=m;
	}
	
	public void display(){
		System.out.println(name);
		System.out.println(roll);
		System.out.println(p);
		System.out.println(c);
		System.out.println(m);
	}
}
class MethodOverriding{
	public static void main(String[] args){
		Sciencestudent s1 = new Sciencestudent("krish",31,94,91,97);
		s1.display();      //display is overriden 
		Ssc_student s2 = new Ssc_student("teesha",16);
		s2.display();
	}
}