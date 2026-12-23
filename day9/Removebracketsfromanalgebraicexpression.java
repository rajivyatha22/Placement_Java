package day9;
import java.util.*;
public class Removebracketsfromanalgebraicexpression {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String s = sc.nextLine();

        s = s.replaceAll("[(){}\\[\\]]", "");

        System.out.println("Result: " + s);


	}

}
