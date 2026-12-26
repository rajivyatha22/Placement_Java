package day12;

public class CalculateAverageMarks {

	public static void main(String[] args) {
        int marks[] = {85, 90, 65, 95, 70};

        int sum = 0;

        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }

        double average = (double) sum / marks.length;

        System.out.println("Total Marks = " + sum);
        System.out.println("Average Marks = " + average);

	}

}
