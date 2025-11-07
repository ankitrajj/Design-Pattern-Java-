package in.ankit.shapecolor;

public class Test {

	public static void main(String[] args) {
           
		Shape s1 = new Triangle(new RedColor());
		s1.applyColor();
		
		Shape s2 = new Square(new BlueColor());
		s2.applyColor();
	}

}
