class Order{
	private String userName;
	private String restaurant;
	static int itemsCount;
	private int totalAmount;
	
	Order(String userName,String restaurant,int itemsCount,int totalAmount){
		this.userName=userName;
		this.restaurant=restaurant;
		this.itemsCount=itemsCount;
		this.totalAmount=totalAmount;
	}
	Order(String userName,String restaurant){
		this.userName=userName;
		this.restaurant=restaurant;
		this.itemsCount=0;
		this.totalAmount=0;
	}
	public void addItem(int price){
		totalAmount=totalAmount+price;
		itemsCount=itemsCount+1;
	}
	public void printBill(){
		System.out.println(itemsCount+" items ordered from "+restaurant+" for "+totalAmount);
	}
}
class FoodOrder{
	public static void main(String[] args){
		Order o1 = new Order("krish","hardasmal",3,300);
		o1.addItem(100);
		o1.printBill();
	}
}