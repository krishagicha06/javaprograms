class Student{
	private String subject;
	private String taskDescription;
	private boolean isCompleted;
	
	Student(String subject, String taskDescription,boolean isCompleted){
		this.subject=subject;
		this.taskDescription=taskDescription;
		this.isCompleted=isCompleted;
	}
	Student(String subject){
		this.subject=subject;
		this.taskDescription="read notes";
		this.isCompleted=false;
	}
	public void markComplete(){
		isCompleted=true;
	}
	public void printTask(){
		if(isCompleted){
			System.out.println("your task was "+taskDescription+" and its completed");
		}
		else{
		System.out.println("your task was "+taskDescription+" and its not completed");
		}
	}
}
class StudyTask{
	public static void main(String[] args){
		Student s1 = new Student("maths","problem 1 and 2",true);
		Student s2 = new Student("maths","problem 3 and 4",false);
		Student s3 = new Student("maths","problem 5 and 6",false);
		Student s4 = new Student("java");
		s1.printTask();
		s2.printTask();
		s2.markComplete();
		s2.printTask();
		s3.printTask();
		s4.printTask();
	}
}