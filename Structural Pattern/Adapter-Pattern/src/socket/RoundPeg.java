/* Target side interface
*/
package socket;

public class RoundPeg {
	private double radius;

	public RoundPeg() {  // When a child class object is created, the default
	}                    // constructor of the parent class is always called first, 
	                     // followed by the child class's constructor.		
	public RoundPeg(double radius) {
		this.radius = radius;
	}
	public double getRadius() {
		return radius;
	}
}
