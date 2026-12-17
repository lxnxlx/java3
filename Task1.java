import java.math.BigInteger;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Введите N > 2: ");
        int n = in.nextInt();
        if (n <= 2) {
            System.out.println("Нужно N > 2.");
            return;
        }
        // BigInteger позволяет вычислять и большие числа Фибоначчи.
        BigInteger[] fibonacci = new BigInteger[n];
        fibonacci[0] = BigInteger.ONE;
        fibonacci[1] = BigInteger.ONE;
        for (int i = 2; i < n; i++) {
            fibonacci[i] = fibonacci[i - 1].add(fibonacci[i - 2]);
        }
        for (int i = 0; i < n; i++) {
            System.out.println("F" + (i + 1) + " = " + fibonacci[i]);
        }
    }

}
