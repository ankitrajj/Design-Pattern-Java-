package interestrate;

public class InterestRateStrategy {
	private Customer customer;

	public InterestRateStrategy(Customer customer) {
		super();
		this.customer = customer;
	}

	public Customer getCustomer() {
		return customer;
	}
	
	public void decideInterestRate(){
		customer.interestRate();
	}

}
