package carfactory;

public class Driver {

	public static void main(String[] args) {
		
		CarFactory indianCarfactory = new IndianCarFactory();
		Car indianCar = indianCarfactory.createCar();
		CarSpecification indianSpecification = indianCarfactory.createSpecification();
		indianCar.assemble();
		indianSpecification.display();
	}
}
