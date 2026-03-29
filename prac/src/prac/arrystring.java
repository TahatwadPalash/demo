package prac;

public class arrystring {
	public static void main(String[] args) {

		String str[] = {"palash","aman","sudarshan ","madhu","bhagyesh"};
		String st="palash";
		
		for(int i=0;i<str.length;i++) {
			System.out.println(str[i]);
		}
		
		System.out.println("=============");
		
		for (String s :str) {
			if(s.equals(st)) {
				System.out.println("palash is found");
				break;
			}else {
				System.out.println("not found");
				
			}
		}
	}
}
