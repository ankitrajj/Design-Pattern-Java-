package in.ankit;

public class MyThread extends Thread {
	public static void main(String[] args) {

		MyThread t1 = new MyThread();
		MyThread t2 = new MyThread();
		t1.setName("Thread1");
		t2.setName("Thread2");
		t1.start();
		t2.start();
	}

	@Override
	public void run() {
		Singleton s4 = Singleton.getInstance();
		System.out.println(Thread.currentThread().getName());
		System.out.println(s4.hashCode());
		Singleton s5 = Singleton.getInstance();
		System.out.println(Thread.currentThread().getName());
		System.out.println(s5.hashCode());
	}

}
