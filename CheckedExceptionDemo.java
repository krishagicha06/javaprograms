import java.io.*;
class InputDemo{
	public void readinput() throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("enter your name:");
		String name = br.readLine();
		System.out.println("your name is : "+ name);
	}
}




class CheckedExceptionDemo {
	public static void main(String[] args) throws IOException{
		/*BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("enter your name:");
		try{
			String name = br.readLine();
			System.out.println("your name is : "+ name);
		}
		catch(IOException e){
					System.out.println(e.getMessage());

		}*/
		InputDemo ip = new InputDemo();
		ip.readinput();
		
	}
}