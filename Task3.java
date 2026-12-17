import java.util.Scanner;

public class Task3 {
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
        int[] b = transform(a);
        for (int value : b) {
            System.out.print(value + " ");
        }
    }

    static int[] transform(int[] a) {
        // Записываем результат в отдельный массив.
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 10) {
                b[i] = a[i] % 10;
            } else {
                b[i] = a[i] + 9;
            }
        }
        return b;
    }
}
