public class lab5 {

    // Метод суммы двух чисел
    public static int sum(int a, int b) {
        return a + b;
    }

    // Перегруженный метод суммы трех чисел
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    // Метод проверки, является ли число чётным
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    // Метод вывода сообщения на экран
    public static void printMessage(String message) {
        System.out.println(message);
    }

    public static void main(String[] args) {
        // Вызов метода sum для двух чисел
        int sumTwo = sum(5, 10);
        printMessage("Сумма двух чисел 5 и 10: " + sumTwo);

        // Вызов перегруженного метода sum для трех чисел
        int sumThree = sum(5, 10, 15);
        printMessage("Сумма трех чисел 5, 10 и 15: " + sumThree);

        // Проверка, является ли число чётным
        int number = 8;
        boolean isNumberEven = isEven(number);
        printMessage("Число " + number + " чётное: " + isNumberEven);

        number = 7;
        isNumberEven = isEven(number);
        printMessage("Число " + number + " чётное: " + isNumberEven);
    }
}

