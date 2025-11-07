/* Fitting square pegs to round holes. 
 * 
 * ----Round Hole Class that contains a method that validates fit functionality------
 * */

package socket;

public class RoundHole {
	private double radius;

	public double getRadius() {
		return radius;
	}

	public RoundHole(double radius) {
		this.radius = radius;
	}

	public boolean fit(RoundPeg rpeg) {
		return (this.radius >= rpeg.getRadius());

	}
}
