package inherantance;
class animals{
	void eat() {
		System.out.println("Animal can eat");
	}
}
class Dogs extends animals{
	void bark() {
		System.out.println("Dog will bark");
	}
}
class cat extends animals{
	void meow() {
		System.out.println("cat will meow");
	}
}
public class hierarchicalinheritance {

	public static void main(String[] args) {
		Dogs d=new Dogs();
		d.eat();
		d.bark();
		cat c=new cat();
		c.eat();
		c.meow();
	}

}
