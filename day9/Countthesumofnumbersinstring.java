package day9;
import java.util.*;
public class Countthesumofnumbersinstring {

	public static void main(String[] args) {
	       Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a string: ");
	        String s = sc.nextLine();

	        int sum = 0;

	        for (int i = 0; i < s.length(); i++) {
	            if (Character.isDigit(s.charAt(i))) {
	                sum += s.charAt(i) - '0';
	            }
	        }

	        System.out.println("Sum = " + sum);

	}

}
