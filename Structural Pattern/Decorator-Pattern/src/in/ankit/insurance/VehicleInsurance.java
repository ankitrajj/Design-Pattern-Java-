package in.ankit.insurance;

public class VehicleInsurance extends InsuranceDecorator {

	public VehicleInsurance(Insurance decoratedInsurance) {
		super(decoratedInsurance);
	}
	@Override
	public String getDescription() {
		return decoratedInsurance.getDescription()+" Including Vehicle";
	}
	@Override
	public double getCost() {
		return decoratedInsurance.getCost()+800.0;
	}
}

class DeathInsurance extends InsuranceDecorator {

	public DeathInsurance(Insurance decoratedInsurance) {
		super(decoratedInsurance);
	}
	@Override
	public String getDescription() {
		return decoratedInsurance.getDescription()+" Including death";
	}
	@Override
	public double getCost() {
		return decoratedInsurance.getCost()+700.0;
	}
}