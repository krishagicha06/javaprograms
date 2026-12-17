class Student{
	int roll;
	String name;
	static int count=0;
	Student(String name,int roll){
		this.name=name;
		this.roll=roll;
		count++;
	}
	
	
}
class StaticMethods{
	public static void main(String[] args){
		Student s1 = new Student("krish1",31);
		System.out.println(Student.count);
		Student s2 = new Student("krish2",32);
		System.out.println(Student.count);
		Student s3 = new Student("krish3",33);
		System.out.println(Student.count);
		Student s4 = new Student("krish4",34);
		System.out.println(Student.count);
		Student s5 = new Student("krish5",35);
		System.out.println(Student.count);
		
	}
}