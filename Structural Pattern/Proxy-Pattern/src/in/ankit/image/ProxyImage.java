/* The ProxyImage acts as a surrogate for the Real Image,
 * maintaining a reference to the real  image object.
*/
package in.ankit.image;

public class ProxyImage implements Image {    
	private RealImage realImage;
	private String filename;
	
	public ProxyImage(String filename){
		this.filename = filename;
	}
	
	@Override
	public void display() {
		if(realImage == null){
			realImage = new RealImage(filename);
		}	
	    realImage.display();
	}
}
