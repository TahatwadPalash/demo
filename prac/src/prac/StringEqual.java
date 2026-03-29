package prac;

public class StringEqual {

	public static void main(String[] args) {

		String p = "Palash";
		String p1 = "Palash";
		String p4 = "Palashh";
		
		String p2 = new String("Palash");
		String p3 = new String("Palash");
		
		System.out.println(p.equals(p1)); // true
		System.out.println(p.equals(p2)); // true
		
		System.out.println(p==p1); //true
		System.out.println(p==p4); //false
		System.out.println(p==p2); //false
		
		System.out.println(p3.equals(p1)); //true
		System.out.println(p3==p1); //false
		
	}

}
