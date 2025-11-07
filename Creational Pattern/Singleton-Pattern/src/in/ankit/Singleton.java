package in.ankit;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Singleton implements Serializable, Cloneable {
	// static public Singleton s = new Singleton(); // In Eager Initialization, the Singleton object is created, when the class is loaded.

	private static Singleton instance; // Lazy Initialization. { The singleton object is created, when it is called.}
	private Singleton() throws Exception { // Make the constructor private.
		if(instance!=null) {
			throw new Exception();
		}
	}
	
	/*Concurrency problem in Lazy Loading occurs when two classes access getInstance() method at very first time.*/
	public static Singleton getInstance() { 
		/* Double check Locking */
		if (instance == null) {  // First check for the very first time, when object is null. 
			synchronized (Singleton.class) {
				if (instance == null) {  //Second check for the object creation
					try {
						instance = new Singleton();  // For Lazy Intialization
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
		}
		return instance;
	}
	

	Object readResolve() { // Returns same object "s" after de-serialization.
		return instance;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
	//	return super.clone();
		return instance;
	}
    
	
	
	
	
}
/* We can break the singleton using
 * Reflection API
 * Serialization
 * Clone
 * MultiThreading 

 * readObject() is responsible for reading the serialized data and restoring the
 * object's state. readResolve() is called after readObject() to potentially
 * replace the object that readObject() created.
 */