package in.ankit;

public class Test {
    public static void main(String[] args) {
    	Customer c1 = new Customer("Ankit");
    	Customer c2 = new Customer("Anki");
    	Customer c3 = new Customer("Ank");
    	Customer c4 = new Customer("An");
    	Customer c5 = new Customer("A");
    	
    	Company lic = new Company("LIC");
    	Company tata = new Company("TATA");
    	
    	lic.addSubscriber(c1);
    	lic.addSubscriber(c2);
    	lic.addSubscriber(c3);
    	
    	tata.addSubscriber(c4);
    	tata.addSubscriber(c5);
    	
    	lic.notifyCustomer("Something on the way!!");
    	tata.notifyCustomer("Hold tight!!");
	}
}
