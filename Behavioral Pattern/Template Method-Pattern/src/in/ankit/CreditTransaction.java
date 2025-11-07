package in.ankit;

/*Concrete Classes can override all of the steps, but not the template method itself.*/
public class CreditTransaction extends Transaction {
	private Account account;
    
	public CreditTransaction(Account account) {
		super();
		this.account = account;
	}
	@Override
	public boolean authenticate() {
		System.out.println("Credit transaction authorized!!");
		return true;
	}

	@Override
	public boolean validate() {
		System.out.println("Credit transaction validated!!");
		return true;
	}

	@Override
	public boolean transaction(double amount) {
		account.creditTransaction(amount);
		return true;
	}
	

}
