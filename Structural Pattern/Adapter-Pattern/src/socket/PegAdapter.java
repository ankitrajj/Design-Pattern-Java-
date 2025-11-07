/* Create a adapter class and extends it to the target class side interface. 

*/
package socket;

public class PegAdapter extends RoundPeg{
	
	private SquarePeg speg; // Add a field to the adapter class to store a reference
	                           // to the service object.
	public PegAdapter(SquarePeg speg) {
		super();
		this.speg = speg;
	}
	
	// Handling the data format conversion (Width to Square) only. {Leave the other methods of the target class} 
	@Override
	public double getRadius() {		
		return (Math.sqrt(Math.pow((speg.getWidth()/2), 2)*2));
	}
	
	
              
}
