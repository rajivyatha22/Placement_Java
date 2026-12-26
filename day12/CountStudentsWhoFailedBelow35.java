package day12;

public class CountStudentsWhoFailedBelow35 {

	public static void main(String[] args) {
        int marks[] = {85, 30, 65, 45, 90, 25, 55};
        int count = 0;

        for (int i = 0; i < marks.length; i++) {

            if (marks[i] < 35) {
                count++;
            }
        }

        System.out.println("Failed Students = " + count);

	}

}
