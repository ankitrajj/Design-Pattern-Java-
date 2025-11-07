package simplefactory;

public class EmailNotification implements Notification {

	@Override
	public void notified() {
		System.out.println("Email notification.");		 
	}

}
