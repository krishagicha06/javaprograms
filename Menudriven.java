class Menudriven{
	public static void main(String[] args){
		int choice,x,y;
		choice=1;
		x=3;
		y=4;
		System.out.println("1.add 2.substract 3.multiply 4.divide");
		switch(choice)
		{
			case 1:System.out.println("3+4="+(x+y));
			case 2:System.out.println("3-4="+(x-y));
			case 3:System.out.println("3*4="+(x*y));
			case 4:System.out.println("3/4="+(x/y));
			
		}
	}
}