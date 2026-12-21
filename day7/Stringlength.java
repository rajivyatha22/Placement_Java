package day7;

public class Stringlength {

	public static void main(String[] args) {
		String s="Rajiv Yathav,Mugil Nishanth";
		System.out.println("String = "+s);
		System.out.println("length = "+s.length());
		System.out.println("signle char = "+s.charAt(0));
		System.out.println("substring = "+ s.substring(5));
		System.out.println("substring = "+ s.substring(0,5));
		System.out.println("Index return = "+ s.indexOf("Yath"));
		
		String arr[]=s.split(",");
		for(int i=0; i<arr.length; i++) {
			System.out.println("Split = "+arr[i]);
		}
		
		String s1=new String("Java");
		String s2=new String("Java");
		System.out.println("Equal is: "+s1==s2);
		System.out.println("Equals is: "+s1.equals(s2));
	}

}
