package carfactory;

public class IndianCarFactory implements CarFactory {

	@Override
	public Car createCar() {
		return new Bolero();
	}

	@Override
	public CarSpecification createSpecification() {
		return new IndianSpecification();
	}

}
