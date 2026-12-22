package day8;
import java.util.regex.*;
import java.util.*;
public class vaildatephonenumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter mobile number: ");
		String mobile=sc.nextLine();
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("Vaild mobile number");
		}else{
			System.out.println("Invaild");
		}
	}

}
