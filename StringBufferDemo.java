class StringBufferDemo{
	public static void main(String[] args){
		
		//constructors:
		//1.default
		//2.passed a string literal
		
		
		
		//functions
		//1.length()- tells the length
		//2.capacity()- no. of elements it can hold
		//3.ensureCapacity()- ensures the capacity , if not satisfying already then increase the capacity
		//4.append()- appends to end
		//5.setLength()- sets the length, cuts the remaining chars, be careful
		//6.charAt(index i)- returns the char at index i
		//7.setCharAt(index,char)- sets the character at given index...
		//8.insert(index,char) - inserts the character and moves it away
		//9. replace(from,to,string)-  1 se 4 index tak add krega joh maine string daali
		//10.reverse()- reverses the string
		//11.delete(from,to)- 1 se 5 tak sab delete krega
		//12.deleteCharAt(index)- index wala char delete krega 
		
		
		StringBuffer sb = new StringBuffer();
		System.out.println(sb.length());
		System.out.println(sb.capacity());
		
		
		StringBuffer sb1 = new StringBuffer("hello");
		System.out.println(sb1.length());
		System.out.println(sb1.capacity());
		sb1.append(" world");
		System.out.println(sb1);
		
		StringBuffer sb2 = new StringBuffer(5);     // 5 is the capacity of sb2...
		System.out.println(sb2.length());
		System.out.println(sb2.capacity());
		
		
		sb2.ensureCapacity(17);      // if greater then 5*2+2 then the number which i have given otherwise 5*2+2 aaega...
		System.out.println(sb2.length());
		System.out.println(sb2.capacity());
		
		
		sb1.setLength(3);
		System.out.println(sb1);
		
		sb1.append("lo  world");
		
		
		for(int i = 0; i<sb1.length();i++){
			System.out.println(sb1.charAt(i));
		}
		
		System.out.println("after setting to h at 2nd");
		sb1.setCharAt(2,'h');
		for(int i = 0;i<sb1.length();i++){
			System.out.println(sb1.charAt(i));
		}
		
		sb1.insert(1,"h");
		System.out.println(sb1);
		
		sb1.replace(1,4,"teeeeee");
		System.out.println(sb1);
		
		
		sb1.reverse();
		System.out.println(sb1);
		
		
		sb1.reverse();
		
		sb1.deleteCharAt(1);
		System.out.println(sb1);
		
		sb1.delete(1,5);
		System.out.println(sb1);
	
	
	}
}