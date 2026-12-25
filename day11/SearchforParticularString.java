package day11;
import java.util.Scanner;

public class SearchforParticularString {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a[] = {"Apple", "Banana", "Mango", "Orange"};

        System.out.print("Enter string to search: ");
        String search = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < a.length; i++) {

            if (a[i].equalsIgnoreCase(search)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("String Found");
        } else {
            System.out.println("String Not Found");
        }

	}

}
