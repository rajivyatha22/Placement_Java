package day10;
import java.util.Scanner;

public class recursionandbitwiseAND {

		static boolean isPowerOfTwo(long n) {

	        // Base cases
	        if (n == 1) {
	            return true;
	        }

	        if (n <= 0 || (n & 1) != 0) {
	            return false;
	        }

	        // Recursive call
	        return isPowerOfTwo(n >> 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        long n = sc.nextLong();

	        System.out.println(isPowerOfTwo(n) ? "YES" : "NO");

	        sc.close();
	    }

	}


