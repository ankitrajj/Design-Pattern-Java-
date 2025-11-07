package in.ankit.coffee;
/*--------- Decorator Concrete classes------------
 * They extends Decorator class and override both methods to decorate the plain coffee.  
*/
public class MilkDecorator extends CoffeeDecorator {
	public MilkDecorator(Coffee decoratedCoffee) {
		super(decoratedCoffee);
	}	
	@Override
	public String getDescription() {
		return decoratedCoffee.getDescription()+ " with Milk";
	}
	@Override
	public double getCost() {
		return decoratedCoffee.getCost()+10.0;
	}

}


class SugarDecorator extends CoffeeDecorator {
	public SugarDecorator(Coffee decoratedCoffee) {
		super(decoratedCoffee);
	}
	@Override
	public String getDescription() {
		return decoratedCoffee.getDescription()+ " with Sugar";
	}
	@Override
	public double getCost() {
		return decoratedCoffee.getCost()+5.0;
	}

}