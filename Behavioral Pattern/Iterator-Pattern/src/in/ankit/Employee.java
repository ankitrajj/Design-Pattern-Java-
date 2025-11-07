package in.ankit;

public class Employee {
	@SuppressWarnings("unused")
	private String name;
	private double salary;

	public Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
	
	public double getSalary() {
		return salary;
	}

}
