package oops;

class Student0{
	private int rollno;
	private String name;
	public void setdata(int r, String a) {
		rollno=r;
		name=a;
	}
	public void display() {
		System.out.println("Roll No: "+rollno);
		System.out.println("Namr: "+name);
	}
}
public class setdata {

	public static void main(String[] args) {
		Student0 s=new Student0();
		s.setdata(101,"rajiv");
		s.display();
	}
}
