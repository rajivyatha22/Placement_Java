package day11;

public class FindtheLongestandShortestString {

	public static void main(String[] args) {
        String a[] = {"Apple", "Banana", "Kiwi", "Orange"};

        String longest = a[0];
        String shortest = a[0];

        for (int i = 1; i < a.length; i++) {

            if (a[i].length() > longest.length()) {
                longest = a[i];
            }

            if (a[i].length() < shortest.length()) {
                shortest = a[i];
            }
        }

        System.out.println("Longest String = " + longest);
        System.out.println("Shortest String = " + shortest);

	}

}
