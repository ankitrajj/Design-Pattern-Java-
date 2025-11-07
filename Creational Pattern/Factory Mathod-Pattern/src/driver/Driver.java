package driver;

import pizza.Pizza;
import pizzastore.NYPizzaStore;
import pizzastore.PizzaStore;

public class Driver {
	public static void main(String[] args) {
		
		PizzaStore pizzaStore = new NYPizzaStore();
		Pizza pizza = pizzaStore.orderPizza("cheese");
		System.out.println("I got \""+pizza.getName()+"\".");
			
	}
}
