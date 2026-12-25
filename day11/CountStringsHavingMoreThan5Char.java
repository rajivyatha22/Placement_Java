package day11;

public class CountStringsHavingMoreThan5Char {

	public static void main(String[] args) {
        String a[] = {"Apple", "Banana", "Kiwi", "Orange", "Mango"};
        int count = 0;

        for (int i = 0; i < a.length; i++) {

            if (a[i].length() > 5) {
                count++;
            }
        }

        System.out.println("Count = " + count);

	}

}
