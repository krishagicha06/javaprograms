class StringReverse{
	public static void main(String[] args){
		String s1 = new String("hello");
		/*char[] chars = s1.toCharArray();
		String s2 = "";
		for(int i = chars.length-1;i>=0;i--){
			s2+=s1.charAt(i);
		}
		System.out.println(s2)*/
		String s2;
		for(int i = 0; i<(s1.length())-1;i++){
			for(int j=(s1.length())-1; j>=0;j--){
				s2 = s1.replace(charAt(i),charAt(j));

			}
		}
	}
}