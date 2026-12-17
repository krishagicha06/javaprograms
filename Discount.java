class Product{
	private String productName;
	private int price;
	private int discountPercent;
	
	Product(String productName,int price,int discountPercent){
		this.productName=productName;
		this.price=price;
		this.discountPercent=discountPercent;
	}
	Product(String productName,int price){
		this.productName=productName;
		this.price=price;
		this.discountPercent=10;
	}
	int getFinalPrice(){
		int amount=price - price * discountPercent / 100;
		return amount;
	}
}
class Discount{
	public static void main(String[] args){
		Product p1 = new Product("laptop",50000,20);
		Product p2 = new Product("laptop",50000);
		System.out.println(p1.getFinalPrice());
		System.out.println(p2.getFinalPrice());
	}
}
	
