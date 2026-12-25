package day11;

public class CountStringsEndingwithParticularCharacter {

	public static void main(String[] args) {
        String a[] = {"Apple", "Orange", "Mango", "Grape", "Banana"};
        char ch = 'e';
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (Character.toLowerCase(a[i].charAt(a[i].length() - 1)) == ch) {
                count++;
            }
        }

        System.out.println("Count = " + count);

	}

}
