class EmailChecker{
	public static void main(String[] args){
		String s = new String ("      krishagicha@gmail.coM");
		String email = s.trim().toLowerCase();
		
		if(email.endsWith(".com") && email.contains("@")){
			System.out.println("it is valid");
		}
		else{
			System.out.println("it is not valid");
		}
	}
}