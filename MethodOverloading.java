class Figure{
	float ans;
	final float pi=3.14f;
	public float area(int side){
		ans=side*side;
		return ans;
	}
	public float area(int base,float height){
		ans=0.5f*base*height;
		return ans;
	}
	public float area(int length,int breadth){
		ans=length*breadth;
		return ans;
	}
	public float area(float radius){
		ans=pi*radius*radius;
		return ans;
	}
}
class MethodOverloading{
	public static void main(String[] args){
		Figure sqaure = new Figure();
		System.out.println(sqaure.area(5));
		System.out.println(sqaure.area(5,6));
		System.out.println(sqaure.area(5,6.0f));
		System.out.println(sqaure.area(5.4f));
		
	}
}