package demo;

public class Overloading {

	public void method() {

		System.out.println("Hello");
	}

	public void method(int a) {
		System.out.println("Hello Method a");
	}

	public void method(int a, int b) {
		System.out.println("Hello method a and b");
	}

	public static void main(String[] args) {

		Overloading overloading = new Overloading();
		overloading.method();
		overloading.method(1);
		overloading.method(1,1);
	}

}
