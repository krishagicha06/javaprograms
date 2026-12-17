//WAJP to create a class Account with member variables(accountid, accountname, amount)
//Create 2 instances of class Account
// Ensure good encapsulation technique
class Account{
	private int accountid;
	private String accountname;
	private int amount;
	
	public String getaccountname(){
		return this.accountname;
	}
	public int getamount(){
		return this.amount;
	}
	public int getaccountid(){
		return this.accountid;
	}
	public void  setaccountname(String accountname){
		this.accountname=accountname;
	}
	public void setamount(int amount){
		if(amount>=0){
			this.amount=amount;
		}
	}
	public void setaccountid(int accountid){
		if(accountid>=1000){
			this.accountid=accountid;
		}
	}
}
	class Accountdemo{
	public static void main(String[] args){
		Account a1 = new Account();
		Account a2 = new Account();
		a1.setaccountid(1001);
		a2.setaccountid(1002);
		a1.setaccountname("teesha");
		a2.setaccountname("krish");
		a1.setamount(2500);
		a2.setamount(1500);
		System.out.println(a1.getaccountname());
		System.out.println(a1.getaccountid());
		System.out.println(a1.getamount());
		System.out.println(a2.getaccountname());
		System.out.println(a2.getaccountid());
		System.out.println(a2.getamount());
	}

	
}
