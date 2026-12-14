package encapsulation;

public class FatherDriver {
	public static void main(String[] args) {
		Father f = new Father(25,"satya");
		System.out.println(f.getAge());
		System.out.println(f.getName());
		
		System.out.println("---------------");
		
		f.setAge(15);
		f.setName("satyanarayan");
		
		System.out.println(f.getAge());
		System.out.println(f.getName());
		
	}

}
