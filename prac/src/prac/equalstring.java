package prac;

public class equalstring {

	public static void main(String[] args) {
		
		String s ="palash";
		String s1="palash";
		
		String s2 = new String("palash");
		String s3 = new String("palash");
		
		int a = 5;
		int b = 5;

		
		
		System.out.println("Checking string with equals method");
		
	
		System.out.println("s equals s1 = " + s.equals(s1)); //true
		
		System.out.println("s equals s2 = " + s.equals(s2)); //true
		
		System.out.println("Checking string with == method");
		
		
		System.out.println("s == s2 =" + s==s2); //false
		
		System.out.println("a == b =" + (a==b)); 
		
		
		/*
		 * System.out.println("s2 == s3 =" + s2==s3); //true
		 * 
		 * System.out.println("s == s1 =" + s==s1); //true
		 */	}
}
