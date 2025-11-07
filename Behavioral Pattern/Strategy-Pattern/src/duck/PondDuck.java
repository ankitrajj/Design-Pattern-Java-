package duck;

public class PondDuck extends Duck {

	public PondDuck() {
		flyBehaviour = new NormalFlyBehaviour();
		quackBehaviour =  new SqueakQuackBehaviour();
	}
	@Override
	public void display() {
        System.out.println("I am a pond duck!!");
	}

}
