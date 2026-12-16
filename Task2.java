import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите размер массива N: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: размер должен быть целым числом.");
                return;
            }
            int n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("Ошибка: размер массива должен быть положительным.");
                return;
            }

            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("A[" + (i + 1) + "] = ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Ошибка: элемент массива должен быть целым числом.");
                    return;
                }
                values[i] = scanner.nextInt();
            }

            int firstViolation = 0;
            for (int i = 1; i < n; i++) {
                if (Math.floorMod(values[i], 2) == Math.floorMod(values[i - 1], 2)) {
                    firstViolation = i + 1; // Нумерация элементов массива начинается с 1.
                    break;
                }
            }
            System.out.println(firstViolation);
        }
    }
}

