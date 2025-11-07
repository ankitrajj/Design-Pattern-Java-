package in.ankit;

public class Driver {
     public static void main(String[] args) {
		Account account = new Account("Ankit",20.00);	
		Transaction tc1 = new DebitTransaction(account);
		tc1.transactionTemplate(8.0);
		
		
				
	}
}
