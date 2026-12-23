package day9;
import java.util.*;
public class first {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a sentence");
		String s=sc.nextLine();
		s=s.toLowerCase();
		boolean pangram=true;
		for(char ch='a';ch<='z';ch++) {
			if(s.indexOf(ch)==-1) {
				pangram=false;
				break;
			}
		}
		if(pangram) {
			System.out.println("It is Pangram");
		}else {
			System.out.println("It's not an Pangram");
		}

	}

}
//pangram is nothing but the sentence need to contain all the alpbate.
