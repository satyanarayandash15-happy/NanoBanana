package inheritance;

public class VehicleDriver {
	public static void main(String[] args){
		Bike b = new Bike();
		System.out.println(b.brand);
		System.out.println(b.cost);
		
		System.out.println("---------------");
		
		Car c = new Car();
		System.out.println(c.brand);
		System.out.println(c.cost);
		
	}

}
