package Com;

public interface Car {
	
	public void Average();
	
	default void MaxSpeed() {
		System.out.println("Max speed is 200");
	}
	
	static void MinSpeed() {
		System.out.println("10 is min speed");
	}
}
