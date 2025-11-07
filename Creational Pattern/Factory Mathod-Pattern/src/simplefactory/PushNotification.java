package simplefactory;

public class PushNotification implements Notification {

	@Override
	public void notified() {
		System.out.println("Push notification.");		 
	}

}
