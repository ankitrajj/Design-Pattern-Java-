package in.ankit;

import java.util.ArrayList;
import java.util.List;

public class Client {
	public static void main(String[] args) {
		List<Employee> employees = new ArrayList<>();
		employees.add(new Employee("A",5000));
		employees.add(new Employee("B",6000));
		employees.add(new Employee("C",7000));
		
		Company company = new Company(employees);
		Iterator<Employee> iterator = company.createIterator();
		
		double totalSalary = 0;
		while(iterator.hasNext()) {
			totalSalary += iterator.next().getSalary();
		}
		System.out.println(totalSalary);
        
		iterator.reset();
	}
}
