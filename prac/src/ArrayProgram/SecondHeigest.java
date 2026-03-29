package ArrayProgram;

public class SecondHeigest {

	public static void main(String[] args) {
		int a[] = { 1, 2, 3, 4, 5, 1, 2, 6 };
		int t = 0;
		
		for ( int i = 0; i < a.length; i++) {

			for (int j = i + 1; j < a.length; j++) {

				if (a[i] > a[j]) {
					t = a[i];
					a[i] = a[j];
					a[j] = t;
				}
				
				
			}

		}
		for(int i=0;i<a.length;i++) {
			
			System.out.println(a[i]);
		}

		
		

	}

}
