import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class lab12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        LocalDate today = LocalDate.now();
        LocalDate birthDate = null;

        // Запрос даты рождения у пользователя с проверкой формата
        while (true) {
            System.out.print("Введите свою дату рождения (дд.мм.гггг): ");
            String input = scanner.nextLine();
            try {
                birthDate = LocalDate.parse(input, formatter);
                break; // Ввод корректен, выходим из цикла
            } catch (DateTimeParseException e) {
                System.out.println("Некорректный формат даты. Попробуйте еще раз.");
            }
        }

        // Расчет возраста
        int age = Period.between(birthDate, today).getYears();

        // Определение следующего дня рождения
        LocalDate nextBirthday = birthDate.withYear(today.getYear());
        if (nextBirthday.isBefore(today) || nextBirthday.equals(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }

        long daysUntilNextBirthday = java.time.temporal.ChronoUnit.DAYS.between(today, nextBirthday);

        // Вывод данных
        System.out.println("Текущая дата: " + today.format(formatter));
        System.out.println("Дата рождения: " + birthDate.format(formatter));
        System.out.println("Возраст: " + age + " лет");
        System.out.println("Дней до следующего дня рождения: " + daysUntilNextBirthday);
    }
}