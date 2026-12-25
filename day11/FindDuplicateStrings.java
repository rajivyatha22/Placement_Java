package day11;

public class FindDuplicateStrings {

	public static void main(String[] args) {
        String a[] = {"Apple", "Banana", "Mango", "Apple", "Orange", "Mango"};

        System.out.println("Duplicate Strings:");

        for (int i = 0; i < a.length; i++) {

            for (int j = i + 1; j < a.length; j++) {

                if (a[i].equals(a[j])) {
                    System.out.println(a[i]);
                    break;
                }
            }
        }

	}

}
