class User{
	private String email;
	private String username;
	private boolean isPremiumUser;
	 
	User(String username,String email,boolean isPremiumUser){
		this.username=username;
		this.email=email;
		this.isPremiumUser=isPremiumUser;
	}
	User(String username,String email){
		this.username=username;
		this.email=email;
		this.isPremiumUser=false;
	}
	public boolean isPremiumUser(){
		return isPremiumUser;
	}
}
class Userdemo{
	public static void main(String[] args){
		User u1= new User("krish","krish@gmail.com",true);
		User u2= new User("krish2","krishagicha@gmail.com");

	if(u1.isPremiumUser()){
		System.out.println("u1 is a premium user");
	}
	else{
		System.out.println("u1 is not a premium user");
	}
		
	}
}
