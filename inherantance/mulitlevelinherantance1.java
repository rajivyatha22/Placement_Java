package inherantance;
class animal{
	void eat() {
		System.out.println("Animal can eat");
	}
}
class dog extends animal{
	void bark() {
		System.out.println("Dog will bark");
	}
}
class puppy extends dog{
	void weep() {
		System.out.println("puppy will weep");
	}
}
public class mulitlevelinherantance1 {

	public static void main(String[] args) {
		puppy p1=new puppy();
		p1.weep();
		p1.bark();
		p1.eat();

	}

}
