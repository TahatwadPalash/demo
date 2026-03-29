package stringg;

public class rev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str ="palash Tahatwad";
		String rev=" ";
		for(int i=str.length()-1;i>=0;i--) {
			System.out.println(str.charAt(i));
			rev = rev + str.charAt(i);
		}

		System.out.println("revvvvv " + rev);
		
		System.out.println("==========");
		
		String s ="fsdsg";
		System.out.println(s.isEmpty());
	}

}
