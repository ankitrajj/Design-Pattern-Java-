package simplefactory;

public class Client {
	public static void main(String[] args) {
		Notification notification = Factory.getNotification("Email");
		notification.notified();
	}
}
