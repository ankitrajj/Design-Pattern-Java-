package in.ankit;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;

public class Test1 {
    public static void main(String[] args) throws Exception {
		Singleton s1 = Singleton.getInstance();
		Singleton s2 = Singleton.getInstance();
		Singleton s3 = Singleton.getInstance();
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		System.out.println(s3.hashCode());
	
		// ..........Serialization.........
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\Ankit Raj\\Desktop\\serialization.txt");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(s1);	
		System.out.println("Serialization completed....");
		oos.close();
	 
		// ..........De-serialization.........
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Ankit Raj\\Desktop\\serialization.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
	    Singleton s4 = (Singleton)ois.readObject(); // Gives the different object.
	    System.out.println(s4.hashCode());
	    ois.close();
	    
/* Static variables − The values of static variables will not be preserved during the
 * de-serialization process. In-fact static variables are also not serialized but since these belongs to the class.
 * After de-serialization they get their current values from the class. 
 */
	    
       // ..........Reflection API.........

	//	Constructor<Singleton> constructor = Singleton.class.getDeclaredConstructor();
		Class<?> cls = Class.forName("in.ankit.Singleton");
		Constructor<?> constructor = cls.getDeclaredConstructor();		
		constructor.setAccessible(true);
		Singleton s6 = (Singleton) constructor.newInstance();
		System.out.println(s6.hashCode());
	
		
		Object clone = s1.clone();
		System.out.println(clone.hashCode());
	}	
}
