package day15;
class Animals {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dogs extends Animals {

    void bark() {
        System.out.println("Dog is barking");
    }
}

class Puppy extends Dogs {

    void play() {
        System.out.println("Puppy is playing");
    }
}
public class AnimalDogPuppy {

	public static void main(String[] args) {
		Puppy p = new Puppy();

        p.eat();
        p.bark();
        p.play();
		// TODO Auto-generated method stub

	}

}
