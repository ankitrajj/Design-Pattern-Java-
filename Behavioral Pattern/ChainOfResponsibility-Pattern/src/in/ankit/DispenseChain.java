package in.ankit;

public interface DispenseChain {
        
	public void setNextChain(DispenseChain chain);	
	public void dispense(Currency cur); 
}
