package in.ankit.clone;

public class Test {
         public static void main(String[] args) throws CloneNotSupportedException {
        	Department d = new Department("HR");
			Employee e1 = new Employee(1,"Ankit",d);
			Employee e2 = (Employee) e1.clone();
			
			e1.setName("Raj");
      		e1.getDept().setDept_name("SE");
			
		//	e1.setDept(new Department("SE"));
			
			System.out.println(e1.getName()+ " : "+e1.getDept().getDept_name());
			System.out.println(e2.getName()+" : "+e2.getDept().getDept_name());
		}
}
