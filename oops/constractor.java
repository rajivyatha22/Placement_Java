package oops;

class Student{
	int id;
	String name;
	Student(){
		id=606;
		name="Rajiv";
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
	
}
public class constractor {

	public static void main(String[] args) {
		Student s1=new Student();
		s1.display();
	}

}
