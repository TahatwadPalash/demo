package prac;

public class trycatchfinally {

	public static void main(String[] args) {

		try {
			System.out.println("try");
			int a =5;
			int b=0;
			//int c = a/0;
			String str=null;
			if(str.equals("palash"))
				
			System.out.println("same");
			
			else
				
				System.out.println("not same");
			
		} catch (Exception e) {
			System.out.println("Catac Exception " + e);
		} finally {
			System.out.println("Finally Block");
		}

	}

}
