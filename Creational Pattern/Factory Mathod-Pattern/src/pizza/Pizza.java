package pizza;

import java.util.ArrayList;
import java.util.Arrays;

import abstractfactory.Cheese;
import abstractfactory.Clams;
import abstractfactory.Dough;
import abstractfactory.Pepperoni;
import abstractfactory.Sauce;
import abstractfactory.Veggies;

public abstract class Pizza {
	
	String name;
	Dough dough;
	Sauce sauce;
	Veggies[] veggies;
	Cheese cheese;
	Pepperoni pepperoni;
	Clams clam;	
	ArrayList<String> toppings = new ArrayList<>(); 
	

	public abstract void prepare();
	
	public void bake() {
		System.out.println("Baking for 25 minutes at 350K.....");
	}
	
	public void cut() {
		System.out.println("Cutting the pizza into diagonal slices......");
	}
	
	public void box() {
		System.out.println("Place pizza in the box......");
	}
	
	
	
	public String getName(){
		return this.name;
	}
	
	public void setName(String name){
		this.name = name;
	}

	@Override
	public String toString() {
		return "Pizza [name=" + name + ", dough=" + dough + ", sauce=" + sauce + ", veggies=" + Arrays.toString(veggies)
				+ ", cheese=" + cheese + ", pepperoni=" + pepperoni + ", clam=" + clam + ", toppings=" + toppings + "]";
	}
	
}
