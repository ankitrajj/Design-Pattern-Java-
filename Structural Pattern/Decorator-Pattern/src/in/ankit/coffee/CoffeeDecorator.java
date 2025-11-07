package in.ankit.coffee;
/*--------- Decorator------------
 * It is an abstract Class that maintains a reference to the decorated coffee object. 
*/
abstract class CoffeeDecorator implements Coffee {
	protected Coffee decoratedCoffee;
	
	public CoffeeDecorator(Coffee decoratedCoffee) {
		this.decoratedCoffee = decoratedCoffee;
	}

	@Override
	public String getDescription() {
		return decoratedCoffee.getDescription();
	}

	@Override
	public double getCost() {
		return decoratedCoffee.getCost();
	}
}
