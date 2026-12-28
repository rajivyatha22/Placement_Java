package day14;

public class parameterpassing {
	
	static void inc(int x) {
		x++;
		System.out.println(x);
	}
	public static void main(String[] args) {
		int a=10;
		inc(a);
		System.out.println(a);

	}
}
