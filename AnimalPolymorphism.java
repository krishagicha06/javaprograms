/*2. Animal Movement

Setup:
Create a base class Animal with method move().

Create two subclasses:

* Bird → override move() to print:
    "Flies in the sky"
* Fish → override move() to print:
    "Swims in water"

Task:
In main(), create an Animal reference pointing to a Fish object. Call move().*/
import java.util.Scanner;
abstract class Animal{
	abstract public void move();
}
class Bird extends Animal{
	public void move(){
		System.out.println("Flies in the sky");
	}
}
class Fish extends Animal{
	public void move(){
		System.out.println("Swims in water");
	}
}
class AnimalPolymorphism{
	public static void main(String[] args){
		Animal ref;
		Bird b1 = new Bird();
		Fish f1 = new Fish();
		Scanner sc = new Scanner(System.in);
		System.out.println("1.Bird  2.Fish");
		int option=sc.nextInt();
		switch(option){
			case 1:ref = b1;
			break;
			case 2:ref = f1;
			break;
			default:ref = f1;
			break;
		}
		ref.move();
		
	}
}