package day12;

public class FindtheFrequencyofEachString {

	public static void main(String[] args) {
        String a[] = {"Apple", "Banana", "Apple", "Mango", "Banana"};

        for (int i = 0; i < a.length; i++) {

            int count = 1;

            if (a[i].equals(""))
                continue;

            for (int j = i + 1; j < a.length; j++) {

                if (a[i].equals(a[j])) {
                    count++;
                    a[j] = "";
                }
            }

            System.out.println(a[i] + " = " + count);
        }

	}

}
