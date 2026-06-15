import java.util.InputMismatchException;
import java.util.Scanner;


public class lab9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number1 = 0;
        int number2 = 0;

        try {
            // Запрос первого числа
            System.out.print("Введите первое целое число: ");
            number1 = scanner.nextInt();

            // Запрос второго числа
            System.out.print("Введите второе целое число: ");
            number2 = scanner.nextInt();

            // Выполнение деления
            int result = number1 / number2;
            System.out.println("Результат деления: " + result);
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: введено не число.");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль невозможно.");
        } finally {
            System.out.println("Работа программы завершена.");
            scanner.close();
        }
    }
}


