class Student{
	//blueprint
	String name;
	int p,c,m;
}
class Studentdemo{
	public static void main(String[] args){
		Student s1=new Student(); //student s1    s1= new student();
		System.out.println(s1.p);
		System.out.println(s1.c);
		System.out.println(s1.m);
		s1.p=70;		// s1 is currently pointing to null and is capable of pointing to student class.
		s1.c=80;
		s1.m=90;
		s1.name="teesha";
		System.out.println(s1.p);
		System.out.println(s1.c);
		System.out.println(s1.m);
		System.out.println(s1.name);
		
		
		
	}
}