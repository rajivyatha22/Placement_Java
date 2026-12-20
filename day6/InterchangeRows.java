package day6;


public class InterchangeRows {
    public static void main(String[] args) {
        int a[][] = {{1, 2}, {3, 4}};

        for (int j = 0; j < 2; j++) {
            int temp = a[0][j];
            a[0][j] = a[1][j];
            a[1][j] = temp;
        }

        System.out.println("After Row Interchange:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
