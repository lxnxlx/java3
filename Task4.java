import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите число строк и столбцов: ");
        int m = in.nextInt();
        int n = in.nextInt();
        if (m <= 0 || n <= 0) {
            System.out.println("Нужны положительные размеры.");
            return;
        }
        int[][] matrix = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // В первом столбце j = 0, а его номер равен 1.
                matrix[i][j] = 5 * (j + 1);
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

}
