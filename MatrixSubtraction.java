public class MatrixSubtraction {
    public static class Matrix {
    int[][] a = {
        {5, 8},
        {7, 6}
    };

    int[][] b = {
        {2, 3},
        {4, 1}
    };

    int[][] c = new int[2][2];

    // Member function to subtract matrices
    void subtract() {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                c[i][j] = a[i][j] - b[i][j];
            }
        }

        System.out.println("Subtracted Matrix:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}


    public static void main(String[] args) {
        Matrix obj = new Matrix();
        obj.subtract();
    }
}