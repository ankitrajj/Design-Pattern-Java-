package simplefactory;

public class SmsNotification implements Notification {

	@Override
	public void notified() {
		System.out.println("SMS notification.");		 
	}

}
