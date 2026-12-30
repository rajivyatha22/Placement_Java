package inherantance;
class animal{
	void eat() {
		System.out.println("eats");
	}
}
class Dog extends animal{
	void bark() {
		System.out.println("dog can bark");
	}
}
class Cat extends animal{
	void meow() {
		System.out.println("cat can meow");
	}
}
class puppy extends Dog{
	void weep() {
		System.out.println("puppy can weep");
	}
}
public class hybirdinheritance {

	public static void main(String[] args) {
		Cat c=new Cat();
		puppy p=new puppy();
	}
}
