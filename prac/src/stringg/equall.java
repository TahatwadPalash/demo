package stringg;



public class equall {

	public static void main(String[] args) {
		
		String str="palashy";
		String str1 ="paditya";
		
		//System.out.println(str.equals(str1));
		
		for(int i=0;i<str.length();i++) {
			
			for(int j=0;j<str1.length();j++) {
				
				if(str.charAt(i) == str1.charAt(j)) {
					System.out.println(" ssssss " + str.charAt(i));
					
				}
			}
			
		}
		
		
		//----------------
		
		
	}
}
