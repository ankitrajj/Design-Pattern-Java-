package remote;

public class GarageOpenCommand implements Command {
	
	Garage garage;
	
	public GarageOpenCommand(Garage garage) {
		this.garage = garage;
	}
	

	@Override
	public void excute() {
		garage.open();
	}

}
