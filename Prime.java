class Prime{
	public static void main(String[] args){
		int x=13;
		int i;
		boolean flag=true;
		for(i=2;i<x;i++){
			if(x%i==0)
			{
				flag=false;
				break;
			}
		}
		    
			
    if(flag)
		{
			System.out.println("its prime");
		}
	else{
			System.out.println("its not prime");
		}
				
			
			
	}
}