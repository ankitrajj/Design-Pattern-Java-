package in.ankit;

public class DebitTransaction extends Transaction {
	private Account account;
       
	public DebitTransaction(Account account) {
		super();
		this.account = account;
	}
    
	@Override
	public boolean authenticate() {
		System.out.println("Debit transaction authorized!!");
		return true;
	}

	@Override
	public boolean validate() {
		System.out.println("Debit transaction validated!!");
		return true;
	}

	@Override
	public boolean transaction(double amount) {
		account.debitTransaction(amount);
		return true;
	}

}
