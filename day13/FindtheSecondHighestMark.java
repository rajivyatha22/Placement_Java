package day13;

public class FindtheSecondHighestMark {

	public static void main(String[] args) {
        int marks[] = {85, 90, 65, 95, 70};

        int highest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] > highest) {
                second = highest;
                highest = marks[i];
            }
            else if (marks[i] > second && marks[i] < highest) {
                second = marks[i];
            }
        }

        System.out.println("Second Highest = " + second);

	}

}
