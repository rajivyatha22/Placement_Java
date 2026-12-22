package day8;
import java.util.*;
import java.util.regex.*;
public class passwordcheck {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).+")) {
            System.out.println("Strong Password");
        } else {
            System.out.println("Weak Password");
        }

	}

}
