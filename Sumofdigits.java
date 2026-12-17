class Sumofdigits{
	public static void main(String[] args){
		int sum=0,digit,num;
		num=345;
		while(num!=0)
		{
			digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		System.out.println(sum);
	}
}
