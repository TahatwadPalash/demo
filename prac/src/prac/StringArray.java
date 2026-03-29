package prac;

public class StringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str[] = { "Palash", "Madhu", "Sudarshan", "Maddi", "aman" };

		/*
		 * for(String s:str) { System.out.println(s); }
		 */
		System.out.println("aaaaa" + str);

		for (int i = 0; i < str.length; i++) {

			System.out.println("hello " + str[i]);
		}

		String name = "palash tahatwad";
		String rev="";

		for (int i = name.length() - 1; i > 0; i--) {
		
		//	System.out.println(name.charAt(i));
		
			rev= rev + name.charAt(i);
		}
             System.out.println("rv " +  rev);
             
             int a[]= {1,2,3,4,5};
             for(int i=0;i<a.length;i++) {
            	 System.out.println(a[i]);
             }
	}

}
