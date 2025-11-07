package in.ankit.insurance;

public class BasicInsurance implements Insurance{

	@Override
	public String getDescription() {
		return "Basic Insurance";
	}
	@Override
	public double getCost() {
		return 2000.00;
	}

}
