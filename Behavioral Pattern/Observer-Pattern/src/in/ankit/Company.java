package in.ankit;

import java.util.ArrayList;
import java.util.List;

public class Company implements CompanyInterface {
	private String company;

	public Company(String company) {
		this.company = company;
	}

	public String getCompany() {
		return company;
	}

	List<CustomerInterface> customer = new ArrayList<>();

	@Override
	public void addSubscriber(CustomerInterface c) {
		customer.add(c);
	}

	@Override
	public void removeSubscriber(CustomerInterface c) {
		customer.remove(c);
	}
	
	@Override
	public void notifyCustomer(String message) {
     customer.forEach(c->c.getNotification(message));
	}
}
