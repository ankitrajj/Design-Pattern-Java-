package duck;

public class NoFlyBehaviour implements FlyBehaviour {

	@Override
	public void fly() {
           System.out.println("I don't know how to fly.");
	}

}
