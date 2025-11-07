/* -----Creating an immutable object------- */

package in.ankit;

public class User {
	private String fname;
	private String lname; // Names variables are mandatory.
	private Integer age;
	private Integer mobile; // Age and mobile variables are optional.


 // Private constructor, only accessible by the Builder.	
	private User () {
	}	
	
	@Override
	public String toString() {
		return fname +" - "+ lname + " -" + age + " - "+ mobile;
	}


	// The Builder class is declare inside the user class.

	public static class Builder{  //Static class is accessed by a class.
		private String fname;
		private String lname;
		private Integer age;
		private Integer mobile;
		
		public Builder(String fname, String lname) {
			this.fname = fname;
			this.lname = lname;
		}
		
		public Builder addAge(Integer age) {
			this.age = age;
			return this;
		}
		public Builder addMobile(Integer mobile) {
			this.mobile = mobile;
			return this;
		}
		
		public User build() {
			User user = new User();		
			user.fname = this.fname;
			user.lname = this.lname;
			user.age = this.age;
			user.mobile = this.mobile;
			return user;  // It returns the current user object.
		}		
		
	}
}
