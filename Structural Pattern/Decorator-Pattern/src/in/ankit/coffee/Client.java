package in.ankit.coffee;

public class Client {
          public static void main(String[] args) {
			Coffee coffee1 = new PlainCoffee();
			System.out.println(coffee1.getDescription()+"::"+coffee1.getCost());
			
			Coffee coffee2 = new SugarDecorator(new PlainCoffee());
			System.out.println(coffee2.getDescription()+"::"+coffee2.getCost());
			
			Coffee coffee3 = new SugarDecorator(new MilkDecorator(new PlainCoffee()));
			System.out.println(coffee3.getDescription()+"::"+coffee3.getCost());
		}
}
