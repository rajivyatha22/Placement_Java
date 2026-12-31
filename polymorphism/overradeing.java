package polymorphism;
class animal{
	void sound() {
		System.out.println("animal make sound");
	}
}
class dog extends animal{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat extends animal{
	@Override
	void sound() {
		System.out.println("Cat soung");
	}
}
public class overradeing {

	public static void main(String[] args) {
		dog d = new dog();
		d.sound();
		cat c = new cat();
		c.sound();
	}

}
