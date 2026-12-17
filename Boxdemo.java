class Box{
		private int l;
		private int b;
		private int h;
		Box(){
			this.l=1;
			this.b=1;
			this.h=1;
		}
		Box(int l){
			this.l=l;
			this.b=l;
			this.h=l;
		}
		Box(int l,int b,int h){
			this.l=l;
			this.b=b;
			this.h=h;
		
			
		}
		public void setl(int l){
			this.l=l;
		}
		public void setb(int b){
			this.b=b;
		}
		public void seth(int h){
			this.h=h;
		}
		public int getl(){
			return this.l;
		}
		public int getb(){
			return this.b;
		}
		public int geth(){
			return this.h;
		}
		public int calculatearea(){
			int area=l*b;
			return area;
		}
		public int calculatevolume(){
			int volume=l*b*h;
			return volume;
		}
		public void display(){
			System.out.println(l+"-"+b+"-"+h);
		}
}
		
class Boxdemo{
	public static void main(String[] args){
		Box b1=new Box(5,5,5);
		Box b2=new Box(6,6,6);
		Box b3=new Box();
		
		System.out.println(b1.getl());
		System.out.println(b1.calculatearea());
		System.out.println(b1.calculatevolume());
		System.out.println(b2.getl());
		System.out.println(b2.calculatearea());
		System.out.println(b2.calculatevolume());
		b1.display();
		System.out.println(b3.getl());
		System.out.println(b3.calculatearea());
		System.out.println(b3.calculatevolume());
		


	}

		
		

	
}