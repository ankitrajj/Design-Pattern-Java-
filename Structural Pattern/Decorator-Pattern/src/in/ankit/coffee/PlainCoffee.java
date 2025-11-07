package in.ankit.coffee;
/*--------- Concrete Class------------
 * It provides the description and the cost of plain coffee.  
*/
public class PlainCoffee implements Coffee{

	@Override
	public String getDescription() {
		return "Plain Coffee";
	}

	@Override
	public double getCost() {
		return 30.0;
	}

}
