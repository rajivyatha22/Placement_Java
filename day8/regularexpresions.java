package day8;
import java.util.regex.*;

public class regularexpresions {

	public static void main(String[] args) {
		String s="Rajiv2223";
		Pattern p=Pattern.compile("[A-z]+");
		Matcher m=p.matcher(s);
		if(m.find()) {
			System.out.println("Number found:"+m.group());
		}
	}

}
