import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            printMenu();
            if (!in.hasNextLine()) {
                return;
            }
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1":
                    double[] data = inputParameters(in);
                    if (data != null) {
                        double[] result = calculate(data);
                        printResult(result);
                    }
                    break;
                case "2":
                    System.out.println("Вычисление площади круга S = πr².");
                    break;
                case "3":
                    System.out.println("Разработчик: Овчинников Максим");
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Выберите пункт от 1 до 4.");
            }
        }
    }

    static void printMenu() {
        System.out.println("1. Расчёт   2. О программе   3. Разработчик   4. Выход");
    }

    static double[] inputParameters(Scanner in) {
        while (true) {
            System.out.print("Введите радиус или слово «выход» для возврата в меню: ");
            if (!in.hasNextLine()) {
                return null;
            }
            String text = in.nextLine().trim();
            if (text.equalsIgnoreCase("выход")) {
                return null;
            }
            try {
                double radius = Double.parseDouble(text.replace(',', '.'));
                double[] data = {radius};
                if (validateParameters(data)) {
                    return data;
                }
                System.out.println("Нужен конечный радиус от нуля.");
            } catch (NumberFormatException e) {
                // Возвращаемся к вводу, если вместо числа пришёл текст.
                System.out.println("Введите число.");
            }
        }
    }

    static boolean validateParameters(double[] data) {
        return data[0] >= 0 && Double.isFinite(data[0]);
    }

    static double[] calculate(double[] data) {
        // В первой ячейке входного массива лежит радиус.
        double radius = data[0];
        double[] result = {Math.PI * radius * radius};
        return result;
    }

    static void printResult(double[] result) {
        System.out.printf("Площадь круга: %.4f%n", result[0]);
    }
}
