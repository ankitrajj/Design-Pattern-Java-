package driver;

import remote.Garage;
import remote.GarageOpenCommand;
import remote.Light;
import remote.LightOnCommand;
import remote.SimpleRemoteControl;

public class RemoteControlTest {

	public static void main(String[] args) {
		
		SimpleRemoteControl remote = new SimpleRemoteControl();
		
		Light light = new Light();
		Garage garage = new Garage();
		
		LightOnCommand lightOn = new LightOnCommand(light);
		GarageOpenCommand garageOpen = new GarageOpenCommand(garage);
		
		remote.setCommand(lightOn);
		remote.buttonWasPressed();
		
		remote.setCommand(garageOpen);		
		remote.buttonWasPressed();
	}
}
