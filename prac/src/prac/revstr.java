package prac;

import java.util.Scanner;

public class revstr {

	public static void main(String[] args) {
		String r ="lal";
		String rev="";
		String pali="hsalaP";
		for(int i=r.length()-1;i>=0;i--) {
		//	System.out.println(r.charAt(i));
			rev =rev + r.charAt(i);
			}
		
		System.out.println(rev);
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the String");
		String p = scan.nextLine();
		
		if(rev.equals(p)) {
			System.out.println("palidrome");
		}else {
			System.out.println("not palidrome");
		}
		}
			

}
