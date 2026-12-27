package day13;

public class FindDifferBetweenHighestLowestMarks {

	public static void main(String[] args) {
        int marks[] = {85, 90, 65, 95, 70};

        int highest = marks[0];
        int lowest = marks[0];

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] > highest) {
                highest = marks[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        int difference = highest - lowest;

        System.out.println("Difference = " + difference);

	}

}
