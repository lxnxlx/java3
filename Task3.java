import java.util.Scanner;

public class Task3 {
    public static long[] transform(int[] a) {
        long[] b = new long[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i] > 10 ? Math.floorMod(a[i], 10) : (long) a[i] + 9;
        }
        return b;
    }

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

            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                System.out.print("A[" + (i + 1) + "] = ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Ошибка: элемент массива должен быть целым числом.");
                    return;
                }
                a[i] = scanner.nextInt();
            }

            long[] b = transform(a);
            System.out.print("Массив B: ");
            for (long value : b) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
