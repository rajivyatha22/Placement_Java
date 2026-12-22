package day8;
import java.util.regex.*;
import java.util.*;
public class vaildedemailaddress {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Email ID");
		String email=sc.nextLine();
		if(email.matches("[a-z0-9.]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
			System.out.println("Vaild Email Address");
		}else {
			System.out.println("Invaild");
		}

	}

}
