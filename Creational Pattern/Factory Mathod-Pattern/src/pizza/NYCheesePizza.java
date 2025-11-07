package pizza;

import abstractfactory.PizzaIngredientFactory;


public class NYCheesePizza extends Pizza {
	
	PizzaIngredientFactory ingredientFactory;

	private String name = "NY Style Sauce and Cheese Pizza";
	
	public NYCheesePizza(PizzaIngredientFactory ingredientFactory) {
		this.ingredientFactory = ingredientFactory;
		
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public void prepare() {
		
		System.out.println("Preparing "+ name);
		dough = ingredientFactory.createDough();
		sauce = ingredientFactory.createSauce();
		cheese = ingredientFactory.createCheese();
	}

}
