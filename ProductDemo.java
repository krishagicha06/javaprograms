//wap to create class product with member variables id,name,quantity 
//create multiple instances of this class 
//create 3 constructors
//1.default constructors
//2.constructors that initializes id and name
//3.constructor that initialized id ,name,quantity all
class Product{
	private int id;
	private String name;
	private int quantity;
	Product(){
		this.name= null;             
		this.id=0;
		this.quantity=0;

	}
	Product(int id,String name){
		this.id=id;
		this.name= name;             
		this.quantity=0;
	}
	Product(int id,String name,int quantity){
		this.id=id;
		this.name= name;             
		this.quantity=quantity;
	}
	

	public String getName(){
		return this.name;
	}
	public int getquantity(){
		return this.quantity;
	}
	public void  setName(String name){
		this.name=name;
	}
	public void setquantity(int quantity){
		if(quantity>=0){
			this.quantity=quantity;
		}
	}
	public int getid(){
		return this.id;
	}
	public void setid(int id){
		this.id=id;
	}
}
class ProductDemo{
	public static void main(String[] args){
		Product p1=new Product(7,"teesha",100);
		Product p2=new Product(8,"teeshaaaa");
		Product p3=new Product();
		System.out.println(p1.getName());
		System.out.println(p1.getquantity());
		System.out.println(p1.getid());
		System.out.println(p2.getid());
		
		
	}
}

	
	
