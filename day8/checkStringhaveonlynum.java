package day8;
import java.util.regex.*;

public class checkStringhaveonlynum {

	public static void main(String[] args) {
		String s="Rajiv";
		if(s.matches("[A-z]+")) {
			System.out.println("only character");
		}else {
			System.out.println("Contain number also");
		}

	}

}
