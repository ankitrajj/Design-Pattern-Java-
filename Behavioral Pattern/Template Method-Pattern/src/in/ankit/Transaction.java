package in.ankit;

public abstract class Transaction {
	
	/*  The Template Method pattern suggests that you break down an algorithm into a series of steps, turn these steps into methods, and put a 
	 * series of calls to these methods inside a "single template method". 
	 * */
	      public final void transactionTemplate(double amount) {          // Make this template final so that everyone follows that particular order.
			if(authenticate() && validate() && transaction(amount) ){
	    		  printStatement();
	    		  notifyUser();
	           }	   
            } 
	      
	     /*Abstract methods must be implemented by every subclass.*/	      
          public abstract boolean authenticate();
          public abstract boolean validate();
          public abstract boolean transaction(double amount);
       
          
        /*Optional methods already have some default implementation, but still can be overridden if needed*/      
          public void printStatement() {
        	  System.out.println("Print statement!!");
          }
          
          public void notifyUser() {
        	  System.out.println("User notified!!");
          }
          
}
