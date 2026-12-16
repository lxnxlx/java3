import java.util.Scanner;

public class Task5 {
    private static final int CALCULATE = 1;
    private static final int PROGRAM_INFO = 2;
    private static final int DEVELOPER_INFO = 3;
    private static final int EXIT = 4;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        double[] parameters = inputParameters(scanner);
                        if (parameters != null) {
                            double[] result = calculate(parameters);
                            printResult(result);
                        }
                        break;
                    case "2":
                        showProgramInfo();
                        break;
                    case "3":
                        showDeveloperInfo();
                        break;
                    case "4":
                        running = false;
                        System.out.println("Работа программы завершена.");
                        break;
                    default:
                        System.out.println("Некорректный пункт меню. Повторите ввод числа от 1 до 4.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nРасчёт площади круга");
        System.out.println("1 — выполнить расчёт");
        System.out.println("2 — информация о программе");
        System.out.println("3 — информация о разработчике");
        System.out.println("4 — выход");
        System.out.print("Выберите пункт меню: ");
    }

    // Возвращает массив параметров расчёта или null при возврате в меню.
    private static double[] inputParameters(Scanner scanner) {
        while (true) {
            System.out.print("Введите радиус (или 'выход' для возврата в меню): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("выход")) {
                return null;
            }
            try {
                double radius = Double.parseDouble(input.replace(',', '.'));
                double[] parameters = {radius};
                if (validateParameters(parameters)) {
                    return parameters;
                }
                System.out.println("Радиус должен быть конечным неотрицательным числом. Повторите ввод.");
            } catch (NumberFormatException exception) {
                System.out.println("Некорректный ввод. Повторите ввод числа или введите 'выход'.");
            }
        }
    }

    private static boolean validateParameters(double[] parameters) {
        return parameters != null && parameters.length == 1
                && Double.isFinite(parameters[0]) && parameters[0] >= 0;
    }

    // Параметр и результат передаются между этапами программы через массивы.
    private static double[] calculate(double[] parameters) {
        double radius = parameters[0];
        return new double[]{Math.PI * radius * radius};
    }

    private static void printResult(double[] result) {
        System.out.printf("Площадь круга: %.4f%n", result[0]);
    }

    private static void showProgramInfo() {
        System.out.println("Программа рассчитывает площадь круга по формуле S = π · r².");
    }

    private static void showDeveloperInfo() {
        System.out.println("Разработчик: Овчинников Максим");
    }
}
