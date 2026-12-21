package day7;

public class inversesofmatrix {

	public static void main(String[] args) {
		double a=1, b=2;
		double c=3, d=4;
		double determinant =(a*d)-(b*c);
		if(determinant==0) {
			System.out.println("inverse is not exist");
		}else {
			System.out.println("inverse matrix");
			System.out.println(d/determinant+" "+(-b/determinant));
			System.out.println(a/determinant+" "+(-c/determinant));
		}

	}

}
