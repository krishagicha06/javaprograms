class CLAdemo{
	public static void main(String[] krish){
		System.out.println(krish[0]);
		System.out.println(krish[1]);
		System.out.println(krish[0]+"+"+krish[1]+"="+(krish[0]+krish[1]));
		//parseInt is a static method of class integer,it is called for class and not for object
		//converts string to integer.
		int num1 = Integer.parseInt(krish[0]);
		int num2 = Integer.parseInt(krish[1]);
		System.out.println(num1+num2);
	}
}