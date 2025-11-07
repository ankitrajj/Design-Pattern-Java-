package pizzastore;

import abstractfactory.ChicagoPizzaIngredientFactory;
import abstractfactory.PizzaIngredientFactory;
import pizza.ChicagoCheesePizza;
import pizza.ChicagoPepperoniPizza;
import pizza.Pizza;

public class ChicagoPizzaStore extends PizzaStore {

	@Override
	public Pizza createPizza(String type) {
		Pizza pizza;
		PizzaIngredientFactory ingredientFactory = new ChicagoPizzaIngredientFactory();
		
		if(type.equals("cheese")) {
			pizza = new ChicagoCheesePizza(ingredientFactory);
			return pizza;
		}		
		else if(type.equals("pepperoni")) {
			return new ChicagoPepperoniPizza(ingredientFactory);
		}else {
		return null;
		}
	}

}
