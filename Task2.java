import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int n = in.nextInt();
        if (n <= 0) {
            System.out.println("Размер должен быть положительным.");
            return;
        }
        int[] a = new int[n];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        // Сравниваем чётность соседей, включая отрицательные числа.
        for (int i = 1; i < n; i++) {
            boolean leftEven = a[i - 1] % 2 == 0;
            boolean rightEven = a[i] % 2 == 0;
            if (leftEven == rightEven) {
                System.out.println(i + 1); // В условии нумерация с единицы.
                return;
            }
        }
        System.out.println(0);
    }

}
