package day7;

public class reversethestring {

	public static void main(String[] args) {
		String s="Rajiv";
		String rev="";
		for(int i=s.length()-1;i>=0; i--) {
			rev=rev+s.charAt(i);
		}
		System.out.println("Name is: "+s);
		System.out.println("Reversed name is: "+rev);

	}

}
