import java.util.Scanner;
class AgeOutOfBoundsException extends  Exception{
	AgeOutOfBoundsException(String message){
		super(message);
	}
}
class CustomException{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age");
		int age = sc.nextInt();
		
		if(age<18){
			try{
				throw new AgeOutOfBoundsException("you are minor");
				
			}
			catch(AgeOutOfBoundsException e){
				System.out.println(e.getMessage());
			}	
		}
		if(age>60){
			try{
				throw new AgeOutOfBoundsException("you are senior citizen");
				
			}
			catch(AgeOutOfBoundsException e){
				System.out.println(e.getMessage());
			}
		}
		System.out.println("Enddd.....");
	}
}