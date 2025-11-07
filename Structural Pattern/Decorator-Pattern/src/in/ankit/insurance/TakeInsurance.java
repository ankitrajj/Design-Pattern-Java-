package in.ankit.insurance;

public class TakeInsurance {
	public static void main(String[] args) {
         Insurance insurance = new VehicleInsurance(new DeathInsurance(new BasicInsurance()));
         System.out.println(insurance.getDescription()+"::"+insurance.getCost());
	}

}
