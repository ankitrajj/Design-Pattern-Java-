package interestrate;

public class Driver {
	public static void main(String[] args) {
		Customer c1 = new NormalCustomer();
		c1.interestRate();
		Customer c2 = new SpecialCustomer();
		c2.interestRate();
		Customer c3 = new Employee();
		c3.interestRate();

	}
}
