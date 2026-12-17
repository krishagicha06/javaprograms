class Student{
	int rollno;
	String name;
	Student(int rollno,String name){
		this.rollno=rollno;
		this.name=name;
	}
	Student(Student s){
		this.name=s.name;
		this.rollno=s.rollno;
	}
	
}
class Copyconstructor{
	public static void main(String[] args){
		Student s1= new Student(1,"foo");
		Student s2= new Student(s1);
		System.out.println(s1.name+"-"+s1.rollno);
		System.out.println(s2.name+"-"+s2.rollno);
	}
}