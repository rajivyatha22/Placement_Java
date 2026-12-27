package day13;

public class FindthePercentageofMarksAbove75 {

	public static void main(String[] args) {
        int marks[] = {85, 90, 65, 95, 70};
        int count = 0;

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] > 75) {
                count++;
            }
        }

        double percentage = (count * 100.0) / marks.length;

        System.out.println("Percentage = " + percentage + "%");

	}

}
