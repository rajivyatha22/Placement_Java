package day8;

public class removedupilcateinstring {

	public static void main(String[] args) {
		String s="Rajiv Yathav";
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(result.indexOf(ch)==-1) {
				result=result+ch;
			}
		}
		System.out.println(result);
	}

}
