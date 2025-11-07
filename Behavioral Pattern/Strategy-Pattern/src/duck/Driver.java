package duck;

public class Driver {

	public static void main(String[] args) {
		
		Duck duck = new PondDuck();
		duck.display();
		duck.performFly();
		
		/*Changing the fly behaviour at runtime.*/
		duck.setFlyBehaviour(new RocketSpeedFlyBehaviour());
		duck.performFly();
		
		duck.makeSound();
	}
}
