import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите количество строк M: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: M должно быть целым числом.");
                return;
            }
            int m = scanner.nextInt();
            System.out.print("Введите количество столбцов N: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: N должно быть целым числом.");
                return;
            }
            int n = scanner.nextInt();
            if (m <= 0 || n <= 0) {
                System.out.println("Ошибка: M и N должны быть положительными.");
                return;
            }

            int[][] matrix = new int[m][n];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    matrix[i][j] = 5 * (j + 1);
                }
            }

            System.out.println("Матрица:");
            for (int[] row : matrix) {
                for (int value : row) {
                    System.out.printf("%6d", value);
                }
                System.out.println();
            }
        }
    }
}
