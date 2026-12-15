package task;
import java.util.*;

public class postivenagative0 {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int r=sc.nextInt();
		if(r>0) {
			System.out.println("Positive");
		}
		else if(r<0) {
			System.out.println("Nagative");
		}
		else {
			System.out.println("Zero");
		}
	}

}
