package socket;

public class Client {
	public static void main(String[] args) {
          RoundHole hole = new RoundHole(5);
          
          PegAdapter square1 = new PegAdapter(new SquarePeg(2));
          if(hole.fit(square1)){
        	  System.out.println("Square peg 1 fits into the round hole.");
          }else {
        	  System.out.println("Square peg 1 doesn't fit into the round hole.");
          }
          
          PegAdapter square2 = new PegAdapter(new SquarePeg(20));
          if(hole.fit(square2)){
        	  System.out.println("Square peg 2 fits into the round hole.");
          }else {
        	  System.out.println("Square peg 2 doesn't fit into the round hole.");
          }
                    
	}         
}
