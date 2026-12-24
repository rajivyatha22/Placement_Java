package day10;
import java.util.Scanner;

public class bitlengthofnumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        int count = 0;

        if (n == 0) {
            count = 1;
        } else {
            while (n > 0) {
                count++;
                n = n >> 1;
            }
        }

        if (count % 2 == 0) {
            System.out.println("EVEN");
        } else {
            System.out.println("ODD");
        }

        sc.close();

	}

}
