package prac;

public class CountNoString {

	public static void main(String[] args) {

		String str ="MS Dhoni is captian of INDIA & CSK";
		String s[] = str.split(" ");
		
		System.out.println("length of Str  " + s.length);
		
		
		
		
		
		String rev="lash";
		String r="";
		for(int i=rev.length()-1;i>=0;i--) {
		
			
			System.out.println(rev.charAt(i));
		}
	}

}
