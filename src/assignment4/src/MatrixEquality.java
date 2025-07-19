public class  MatrixEquality  {
    public static void main(String[] args) {
        int[][] matrix1 = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int[][] matrix2 = {
                {1, 2, 3},
                {4, 5, 6}
        };

        boolean areEqual = areMatricesEqual(matrix1, matrix2);
        System.out.println("Matrices are equal: " + areEqual);
    }

    public static boolean areMatricesEqual(int[][] m1, int[][] m2) {
        if (m1.length != m2.length)
            return false; // Check row count

        for (int i = 0; i < m1.length; i++) {
            if (m1[i].length != m2[i].length)
                return false; // Check column count

            for (int j = 0; j < m1[i].length; j++) {
                if (m1[i][j] != m2[i][j])
                    return false; // Compare elements
            }
        }

        return true;
    }
}

