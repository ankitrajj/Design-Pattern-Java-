package simplefactory;

public class Factory {
    
	public static Notification getNotification(String type) {
		
		if(type.equalsIgnoreCase("SMS")) {		
			return new SmsNotification();
		}	
		else if(type.equalsIgnoreCase("Email")) {
			return new EmailNotification();		
		}
		else if(type.equalsIgnoreCase("Push")) {
			return new PushNotification();			 
		}
		return null;	
	}
}
