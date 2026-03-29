package demo;

public class sumofarray {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3 };
		int ar[] = { 4, 1, 6 };
		int sum=0;
		

		for (int i = 0; i < arr.length; i++) {
			//System.out.println(arr[i]);
			sum = sum +arr[i];
		}
		
		System.out.println(sum);
	}

}
