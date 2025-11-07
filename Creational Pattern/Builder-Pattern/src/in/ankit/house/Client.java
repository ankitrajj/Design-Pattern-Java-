package in.ankit.house;

final class Client {

	public static void main(String[] args) {
              
		House simpleHouse = new House.Builder("WALL","ROOF","DOOR").build();
		System.out.println(simpleHouse);
		
		House luxuryHouse = new House.Builder("WALL","ROOF","DOOR").addPool("POOL").addGarden("GARDEN").build();
		System.out.println(luxuryHouse);
	}

}
