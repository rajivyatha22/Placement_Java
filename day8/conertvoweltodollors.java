package day8;

public class conertvoweltodollors {

	public static void main(String[] args) {
		//without inbuild function
		String s="Rajiv Yathav";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				result=result+"$";
			}else {
				result=result+ch;
			}
		}
		System.out.println("Without inbulid function: "+result);
		
		//with inbulid function
		String s1="Rajiv Yathav";
		String result1=s1.replaceAll("[aeiouAEIOU]","\\$");
		System.out.println("With in bulid function: "+result1);
		
		//consatent into #
		String s2="Rajiv Yathav";
		String result2=s.replaceAll("[^aeiouAEIOU]","#");
		System.out.println("Consatent only: "+result2);

	}

}
