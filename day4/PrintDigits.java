package day4;


public class PrintDigits {
    public static void main(String[] args) {
        int n = 123456;
        int div = 1;

        while (n / div >= 10) {
            div *= 10;
        }

        while (div > 0) {
            System.out.print((n / div) + " ");
            n = n % div;
            div /= 10;
        }
    }
}
