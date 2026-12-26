package day12;

public class CountStudentsWhoScoredAbove50 {

	public static void main(String[] args) {
        int marks[] = {85, 30, 65, 45, 90, 25, 55};
        int count = 0;

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] > 50) {
                count++;
            }
        }

        System.out.println("Students scored above 50 = " + count);
	}

}
