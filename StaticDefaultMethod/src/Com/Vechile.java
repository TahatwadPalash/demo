package Com;

public class Vechile implements Car {

	@Override
	public void Average() {
		// TODO Auto-generated method stub
		System.out.println("Car average is 10");
	}

	
	public static void main(String[] args) {
		Car c = new Vechile();
		c.Average();
		c.MaxSpeed();
		Car.MinSpeed();

	}
}
