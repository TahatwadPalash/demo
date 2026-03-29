package prac;

public class SplitString {

	public static void main(String[] args) {
		
		String str =" My name is palash";
		
		String [] s =str.split(" ");
		
		for(int i=0;i<str.length();i++) {
			System.out.println(str.charAt(i));
		}
		
		
	for (String s1 : s) {
		
		System.out.println(s1);
		
	}
		
	}

}
