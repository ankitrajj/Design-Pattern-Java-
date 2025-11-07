package in.ankit;

public class Customer implements CustomerInterface {
	
	private String name;	
	public Customer(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}

	@Override
	public void getNotification(String message) {
        System.out.println("Hi, "+name+" : "+message);
	}

}
