package day4;


public class LucasSeries {
    public static void main(String[] args) {
        int n = 6;
        int a = 2, b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }
}
