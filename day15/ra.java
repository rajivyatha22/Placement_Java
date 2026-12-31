package day15;

class Student{
	int rollNo;
	String name;
	static String college ="Kite";
	Student(int rollNo,String name){
		this.rollNo=rollNo;
		this.name=name;
	}
	void display() {
		
		System.out.println(rollNo);
		System.out.println(name);
		System.out.println(college);
	}
}
public class ra {

	public static void main(String[] args) {
		Student s1=new Student(10,"rajiv");
		Student s2=new Student(11,"mugil");
	}

}
