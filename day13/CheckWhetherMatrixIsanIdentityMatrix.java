package day13;

public class CheckWhetherMatrixIsanIdentityMatrix {

	public static void main(String[] args) {
        int a[][] = {
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
            };

            boolean identity = true;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (i == j && a[i][j] != 1) {
                        identity = false;
                    }
                    else if (i != j && a[i][j] != 0) {
                        identity = false;
                    }
                }
            }

            if (identity)
                System.out.println("Identity Matrix");
            else
                System.out.println("Not Identity Matrix");

	}

}
