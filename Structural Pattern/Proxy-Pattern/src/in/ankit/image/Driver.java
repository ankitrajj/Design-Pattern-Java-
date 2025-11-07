package in.ankit.image;

/* Proxy is a structural design pattern that provides an object that acts as a substitute for a real service object used by a client.
 * A proxy receives client requests, does some work (access control, caching, etc.) and then passes the request to a service object.
 * */
public class Driver {
     public static void main(String[] args) {
		Image image = new ProxyImage("Image.jpg");
		
		image.display();  // Image will be loaded from disk only when display() is called.

		image.display();  // Image will not be loaded again, as it has been cached in the proxy.
		
	}
}
