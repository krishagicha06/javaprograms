import java.util.Scanner;
abstract class Shape{
	abstract public void calculateArea();
}
class Circle extends Shape{
	int radius;
	final double pi = 3.14;
	Circle(int radius){
		this.radius=radius;
	}
	public void calculateArea(){
		System.out.println("area of circle is :"+(pi*radius*radius) );
	}
}
class Square extends Shape{
	int side;
	Square(int side){
		this.side=side;
	}
	public void calculateArea(){
		System.out.println("area of square is :"+side*side );
	}
}
class PolymorphismDemo{
	public static void main(String[] args){
		/*Shape ref;
		Square s1= new Square(5);
		Circle c1= new Circle(7);
		ref=s1;                    //ref is referring wherever s1 is referring
		ref.calculateArea();
		c1.calculateArea();*/
		Shape ref;
		Square s1= new Square(5);
		Circle c1= new Circle(7);
		Scanner sc = new Scanner(System.in);
		System.out.println("1.square 2.circle");
		int option = sc.nextInt();
		switch(option){
			case 1: ref = s1;
			break;
			case 2: ref = c1;
			break;
			default: 
			ref = c1;
		}
		ref.calculateArea();
	}
}