package day4;


public class KaprekarNumber {
    public static void main(String[] args) {
        int n = 45;
        int square = n * n;
        int temp = n, digits = 0;

        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        int div = 1;
        for (int i = 0; i < digits; i++) {
            div *= 10;
        }

        int right = square % div;
        int left = square / div;

        if (left + right == n)
            System.out.println("Kaprekar Number");
        else
            System.out.println("Not Kaprekar Number");
    }
}
