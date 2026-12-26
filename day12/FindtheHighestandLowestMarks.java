package day12;

public class FindtheHighestandLowestMarks {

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

        System.out.println("Highest Marks = " + highest);
        System.out.println("Lowest Marks = " + lowest);

	}

}
