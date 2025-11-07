package pizzastore;

import abstractfactory.PizzaIngredientFactory;
import abstractfactory.NYPizzaIngredientFactory;
import pizza.NYCheesePizza;
import pizza.NYStylePepperoniPizza;
import pizza.Pizza;

public class NYPizzaStore extends PizzaStore{

	@Override
	public Pizza createPizza(String type) {
		Pizza pizza;
		PizzaIngredientFactory ingredientFactory = new NYPizzaIngredientFactory();
		
		if(type.equals("cheese")) {
			pizza = new NYCheesePizza(ingredientFactory);
			return pizza;
		}		
		else if(type.equals("pepperoni")) {
			return new NYStylePepperoniPizza(ingredientFactory);
		}else {
	    	return null;
		}
	}
}
