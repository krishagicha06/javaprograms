class StringDemo{
	public static void main(String[] args){
		char c1[] = {'a','b','c','d','e','f','g'};
		String s1 = new String("hello"); //constructor accepting string literal(hardcoded constant)
		String s2 = new String(c1);    //constructor accepting char arr
		String s3 = new String();      //default constructor
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		byte b1[]={65,66,67,68};
		String s4 = new String(b1);    //ascii
		System.out.println(s4);
		String s5 = new String(c1,2,4); //char,offset,count
		System.out.println(s4);
		
		//functions of string...
		//1.length()
		//2.charAt(i)-takes index and returns char at that index..
		//3.indexOf(c)-takes char and returns index of that character
		//4.startsWith()-whether it starts with given prefix
		//5.endsWith()- whether it ends with given suffix
		//6.toCharArray()- to convert string to char array
		//7.toUpperCase()-converts to upper 
		//8.toLowerCase()-converts to Lower 
		//9.trim()-removes extra leading and following spaces and returns as a new string original remains same
		//10.contains()-
		//11. .equals() - checks the content equality of 2 strings
		//12. .equalsIgnoreCase()- checks the content equality of 2 strings case insensitive
		//13.compareTo()- returns -ve value if first is small, 0 if both are equal, +ve if 2nd is small and 1st is bigger...
		//14. replace()- replaces every occurence of string literal..
		//15. replaceAll() - replaces every occurence, works with regex..
		//16. replaceFirst()- replaces first occurence, works with regex..
		String s6 = "hello world";
		int count = 0;
		for(int i = 0;i<s6.length();i++){
			if(s6.charAt(i) == 'o'){
				count++;
			}
		}
		System.out.println("count of o is : "+ count);
		System.out.println(s6.indexOf('d'));
		System.out.println(s6.indexOf('z'));
		
		boolean flag1 = s6.startsWith("hello");
		System.out.println(flag1);
		boolean flag2 = s6.endsWith("world");
		System.out.println(flag2);
		char[] chars = s6.toCharArray();
		for(int i=0;i< chars.length;i++){
			System.out.println(chars[i]);
		}
		System.out.println(s6.toUpperCase());
		String s7 = "   hellooo      ";
		String s8 = s7.trim();
		System.out.println(s7);
		System.out.println(s8);
		
		System.out.println(s6.contains("hello"));
		
		
		String s9 = "hello";
		String s10 = "hello";
		String s11 = new String("hello");
		System.out.println(s9==s10);
		System.out.println(s9==s11);
		System.out.println(s9.equals(s10));
		System.out.println(s9.equals(s11)); 
		
		
		String s12 = "hello";
		String s13 = "world";
		int answer = s12.compareTo(s13);
		if(answer<0){
			System.out.println("s12 is smaller");
		}
		else if(answer==0){
			System.out.println("s12 and s13 are equal");
		}
		else{
			System.out.println("s13 is smaller");
		}
		
		String s14 = new String("hello.hello.how.are.hens");
		String s15 = s14.replace("h","p");
		System.out.println(s15);
		String s16 = s14.replaceAll("hello","bye");
		System.out.println(s16);
		String s17 = s14.replaceFirst("h","f");
		System.out.println(s17);
		String s18 = s14.replace(".","p");            // replace() works with literals 
		System.out.println(s18);     // replaceAll() means any char it changes everything and replaceFirst changes 1st char of string
		String s19 = s14.replaceAll(".","bye");      // . is any char in regex
		System.out.println(s19);
		String s20 = s14.replaceFirst(".","bye");
		System.out.println(s20);
		



		
	}
}