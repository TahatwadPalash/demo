package abstractt;

public class Car {

	public void method() {
		System.out.println("method from car");
	}
}

class bike extends Car {

	@Override
	public void method() {
		System.out.println("method from bike");
	}

}
