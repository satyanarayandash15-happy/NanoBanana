package encapsulation;

public class EmployeeDRiver {
public static void main(String[] args) {
	Employee e = new Employee(101,28,78000);
	System.out.println(e.getId());
	System.out.println(e.getAge());
	System.out.println(e.getSal());
	
	System.out.println("--------------");
	
	e.setId(203);
	e.setSal(38585858);
	
	System.out.println(e.getId());
	System.out.println(e.getAge());
	System.out.println(e.getSal());
	
	
	
}
}
