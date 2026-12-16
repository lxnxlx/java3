import java.math.BigInteger;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите N (> 2): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка: N должно быть целым числом.");
                return;
            }
            int n = scanner.nextInt();
            if (n <= 2) {
                System.out.println("Ошибка: N должно быть больше 2.");
                return;
            }

            BigInteger[] fibonacci = new BigInteger[n];
            fibonacci[0] = BigInteger.ONE;
            fibonacci[1] = BigInteger.ONE;
            for (int i = 2; i < n; i++) {
                fibonacci[i] = fibonacci[i - 2].add(fibonacci[i - 1]);
            }

            System.out.println("Первые " + n + " чисел Фибоначчи:");
            for (int i = 0; i < n; i++) {
                System.out.println("F" + (i + 1) + " = " + fibonacci[i]);
            }
        }
    }
}
