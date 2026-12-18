package day4;


public class AdamNumber {
    public static void main(String[] args) {
        int n = 13, rev = 0, temp = n;

        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp = temp / 10;
        }

        int a = n * n;
        int b = rev * rev;

        int r = 0;
        while (b > 0) {
            r = r * 10 + b % 10;
            b = b / 10;
        }

        if (a == r)
            System.out.println("Adam Number");
        else
            System.out.println("Not Adam Number");
    }
}
