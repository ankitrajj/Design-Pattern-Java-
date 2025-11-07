package in.ankit;

public class Account {
	private String name;
	private double balance;

	public Account(String name, double balance) {
		super();
		this.name = name;
		this.balance = balance;
	}

	public String getName() {
		return name;
	}

	public double getBalance() {
		return balance;
	}
    
	public void debitTransaction(double amount) {
		System.out.println("Amount debited!!, The current account balance is: "+(balance-amount));
	}
	
	public void creditTransaction(double amount) {
		System.out.println("Amount credited!!, The current account balance is: "+(balance+amount));
	}
}
