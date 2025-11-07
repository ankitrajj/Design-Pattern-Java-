package in.ankit;

import java.util.Scanner;

public class ATMDispense {
           
	private DispenseChain c1;
	
	public ATMDispense() {
		this.c1 = new Get2000Dispenser(); // Initialize the chain.
		DispenseChain c2 = new Get500Dispenser();
		DispenseChain c3 = new Get100Dispenser();
		
		// Set the chain of responsibility.
		
		c1.setNextChain(c2);
		c2.setNextChain(c3);
	}
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		ATMDispense atm = new ATMDispense();
		while(true){
			int amount = 0;
			System.out.println("Enter the amount multiple of 100: ");
			Scanner scan = new Scanner(System.in);
			amount = scan.nextInt();
			if(amount%100 !=0) {
				System.out.println("Enter the valid amount!!.");
				continue;						
			}			
		    atm.c1.dispense(new Currency(amount));
		}
	}
}
