package pizza;

import abstractfactory.PizzaIngredientFactory;

public class ChicagoPepperoniPizza extends Pizza {

	PizzaIngredientFactory ingredientFactory;

	public ChicagoPepperoniPizza(PizzaIngredientFactory ingredientFactory) {
		this.ingredientFactory = ingredientFactory;
		
	}
	@Override
	public void prepare() {
		
		System.out.println("Preparing "+getName());
		dough = ingredientFactory.createDough();
		sauce = ingredientFactory.createSauce();
		cheese = ingredientFactory.createCheese();
		pepperoni = ingredientFactory.createPepperoni();
	}
}
