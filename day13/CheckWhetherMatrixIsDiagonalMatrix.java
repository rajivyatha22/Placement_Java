package day13;

public class CheckWhetherMatrixIsDiagonalMatrix {

	public static void main(String[] args) {
        int a[][] = {
                {2, 0, 0},
                {0, 5, 0},
                {0, 0, 8}
            };

            boolean diagonal = true;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (i != j && a[i][j] != 0) {
                        diagonal = false;
                    }
                }
            }

            if (diagonal)
                System.out.println("Diagonal Matrix");
            else
                System.out.println("Not Diagonal Matrix");

	}

}
