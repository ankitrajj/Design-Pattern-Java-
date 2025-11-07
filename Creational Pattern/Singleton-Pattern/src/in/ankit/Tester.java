package in.ankit;

public class Tester {
	public static void main(String[] args) throws CloneNotSupportedException {
		Singleton s = Singleton.getInstance();
		Object clone = s.clone(); // {Only accessed, if clone() method is public.}
		System.out.println(s.hashCode());
		System.out.println(clone.hashCode());
	}
}
