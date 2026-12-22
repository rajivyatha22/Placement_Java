package day8;

public class SringBuffer {

	public static void main(String[] args) {
		//string buffer is used to modifire the string class
		
		StringBuffer sb=new StringBuffer("Java");
		sb.append("Programming");
		sb.insert(4, "Language");
		System.out.println(sb);

	}

}
