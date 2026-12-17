class CoffeeOrder{
	private String customerName;
	private String coffeeSize;
	private int price;
	
	CoffeeOrder(String customerName,String coffeeSize,int price){
		this.customerName=customerName;
		this.coffeeSize=coffeeSize;
		this.price=price;
	}
	CoffeeOrder(String customerName,String coffeeSize){
		this.customerName=customerName;
		this.coffeeSize=coffeeSize;
		if(coffeeSize=="s"){
			this.price=100;
		}
		else if(coffeeSize=="m"){
			this.price=150;
		}
		else if(coffeeSize=="l"){
			this.price=200;
		}
	}
	public void upgradeToLarge(){
		coffeeSize="l";
		price=200;
	}
	public void printReceipt(){
		System.out.println("customerName is: "+customerName);
		System.out.println("coffeeSize is  : "+coffeeSize);
		System.out.println("price is       : "+price);
	}
	
}
class CoffeeShop{
	public static void main(String[] args){
		CoffeeOrder c1 = new CoffeeOrder("krish1","m",130);
		CoffeeOrder c2 = new CoffeeOrder("krish2","m");
		c1.printReceipt();
		c2.printReceipt();
		c2.upgradeToLarge();
		c2.printReceipt();
	}
}