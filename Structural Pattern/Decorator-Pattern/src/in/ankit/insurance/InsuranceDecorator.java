package in.ankit.insurance;

abstract class InsuranceDecorator implements Insurance {
	protected Insurance decoratedInsurance;
	
	public InsuranceDecorator(Insurance decoratedInsurance) {
		this.decoratedInsurance = decoratedInsurance;
	}
	@Override
	public String getDescription() {
		return decoratedInsurance.getDescription();
	}
	@Override
	public double getCost() {
		return decoratedInsurance.getCost();
	}
           
}
