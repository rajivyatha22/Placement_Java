package day11;


public class CountStringsStartingwithVowels {

	public static void main(String[] args) {


        String a[] = {"Apple", "Banana", "Orange", "Mango", "Umbrella"};
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            char ch = Character.toLowerCase(a[i].charAt(0));

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }

        System.out.println("Count = " + count);		

	}

}
