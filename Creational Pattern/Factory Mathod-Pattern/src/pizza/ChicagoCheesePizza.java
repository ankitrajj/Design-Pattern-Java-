package pizza;

import abstractfactory.PizzaIngredientFactory;

public class ChicagoCheesePizza extends Pizza {

	PizzaIngredientFactory ingredientFactory;

	public ChicagoCheesePizza(PizzaIngredientFactory ingredientFactory) {
		this.ingredientFactory = ingredientFactory;
		
	}
	@Override
	public void prepare() {
		
		System.out.println("Preparing "+getName());
		dough = ingredientFactory.createDough();
		sauce = ingredientFactory.createSauce();
		cheese = ingredientFactory.createCheese();
	}
}
