package in.ankit.clone;

public class Employee implements Cloneable {
        private int id;
        private String name;
        private Department dept;
        
		public Employee(int id, String name,Department dept) {
			super();
			this.id = id;
			this.name = name;
			this.dept = dept;
		}
		
		public void setId(int id) {
			this.id = id;
		}

		public void setName(String name) {
			this.name = name;
		}
		
		public void setDept(Department dept) {
			this.dept = dept;
		}

		public int getId() {
			return id;
		}
		public String getName() {
			return name;
		}
		public Department getDept() {
			return dept;
		}
	
		@Override
		protected Employee clone() throws CloneNotSupportedException {
			Department d = new Department(this.getDept().getDept_name());
			Employee e = new Employee(this.getId(),this.getName(),d);
			return e;
	//		return super.clone();
		}
        
        
}
