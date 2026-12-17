class AtmCard{
	private int cardNumber;
	private int pin;
	private int balance;
	
	AtmCard(int cardNumber,int pin,int balance){
		this.cardNumber=cardNumber;
		this.pin=pin;
		this.balance=balance;
	}
	public void withdraw(int amount){
		if(amount>balance){
			System.out.println("amount greater than balance cant withdraw");
		}
		else{
		this.balance=this.balance-amount;
		}
	}
	public void deposit(int amount){
		this.balance=this.balance+amount;
	}
	public int getbalance(){
		return this.balance;
	}
}
class AtmCardDemo{
	public static void main(String[] args){
		AtmCard a1= new AtmCard(13,1023,25000);
		System.out.println(a1.getbalance());
		a1.withdraw(10000);
		System.out.println(a1.getbalance());
		a1.deposit(20000);
		System.out.println(a1.getbalance());
	}
}
