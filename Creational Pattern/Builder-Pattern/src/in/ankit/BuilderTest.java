package in.ankit;

public class BuilderTest {
	public static void main(String[] args) {
       
		User user1 = new User.Builder("Ankit", "Raj").build();
		System.out.println(user1);
	    
		User user2 = new User.Builder("Ankit", "Raj").addAge(29).build();
	    System.out.println(user2);
	    
	    User user3 = new User.Builder("Ankit", "Raj").addAge(29).addMobile(87465).build();
	    System.out.println(user3);
				    
	}
}
