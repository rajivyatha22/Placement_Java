package day6;

public class MatrixInverse {
    public static void main(String[] args) {
        double a = 1, b = 2;
        double c = 3, d = 4;

        double det = (a * d) - (b * c);

        if (det == 0) {
            System.out.println("Inverse Not Possible");
        } else {
            System.out.println(d / det + " " + (-b / det));
            System.out.println((-c / det) + " " + (a / det));
        }
    }
}

