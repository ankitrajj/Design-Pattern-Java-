package duck;

public abstract class Duck {
	
	FlyBehaviour flyBehaviour;
	QuackBehaviour quackBehaviour;
	
	Duck(){
		
	}
	
	public void setFlyBehaviour(FlyBehaviour flyBehaviour ) {
		this.flyBehaviour = flyBehaviour;
	}
	
	public void performFly() {
		flyBehaviour.fly();
	}
	
	public void makeSound() {
		quackBehaviour.quack();
	}
	
	public abstract void display();
	
	public void eat() {
		System.out.println("I eat too!!");
	}
		
}
