package in.ankit.house;

public class House {
           private String wall;
           private String roof;
           private String door;
           private String pool;
           private String garden;
       
           // Private constructor, only accessible by the Builder.
           private House (Builder b) {
        	   this.wall = b.wall;
        	   this.roof = b.roof;
        	   this.door = b.door;
        	   this.pool = b.pool;
        	   this.garden = b.garden;
           }

		@Override
		public String toString() {
			return  wall + "::"+ roof + "::" + door + "::" + pool + "::" + garden ;
		}
		// The Builder class is declare inside the object class.
		public static class Builder{
			   private String wall;
	           private String roof;
	           private String door;
	           private String pool;
	           private String garden;
	           
	           public Builder(String wall, String roof, String door) {
	        	   this.wall = wall;
	        	   this.roof = roof;
	        	   this.door = door;
	           }
	           
	           public Builder addPool(String pool) {
	        	   this.pool = pool;
	        	   return this;
	           }
	           
	           public Builder addGarden(String garden) {
	        	   this.garden = garden;
	        	   return this;
	           }
	           
	           public House build() {
	        	   return new House(this); // Calls the private constructor of target class and returns it.
	           }
	           
	           
		}		
           
}
