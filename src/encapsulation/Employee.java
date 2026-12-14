package encapsulation;

public class Employee {
private int id;
private int age;
private double sal;

Employee(int id){
	this.id=id;
	
	
}
Employee(int id,int age){
	this.id=id;
	this.age=age;
	
}
Employee(int id, int age, double sal){
	this.id=id;
	this.age=age;
	this.sal=sal;
	
	
}
public int getId() {
	return id;
}
public int getAge() {
	return age;
}
public double getSal() {
	return sal;
	
}
public void setId(int id) {
	this.id=id;
}
public void setSal(double sal) {
	this.sal=sal;
}
}
