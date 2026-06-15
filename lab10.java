import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class lab10 {
    public static void main(String[] args) {
        String directoryPath = "D:\\lab10";
        String fileName = "students.txt";
        String filePath = directoryPath + "\\" + fileName;

        List<String> students = Arrays.asList("Maria", "Anastasia", "Vlad", "Dima");

        // Создаем директорию, если её нет
        Path dirPath = Paths.get(directoryPath);
        try {
            if (!Files.exists(dirPath)) {
                Files.createDirectories(dirPath);
            }
        } catch (IOException e) {
            System.out.println("Ошибка при создании папки: " + e.getMessage());
            return;
        }

        // Запись списка в файл
        try (FileWriter writer = new FileWriter(filePath)) {
            for (String student : students) {
                writer.write(student + System.lineSeparator());
            }
            System.out.println("Имена успешно записаны в файл.");
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
            return;
        }

        // Вывод пути к файлу для отладки
        System.out.println("Путь к файлу: " + filePath);

        // Запрос у пользователя, хочет ли он вывести содержимое файла
        Scanner scanner = new Scanner(System.in);
        System.out.print("Хотите вывести содержимое файла? (yes/no): ");
        String answer = scanner.nextLine().trim().toLowerCase();

        // Для отладки
        System.out.println("Ваш ответ: " + answer);

        if (answer.equals("yes")) {
            // Чтение файла и вывод
           try {
    List<String> lines = Files.readAllLines(Paths.get(filePath), StandardCharsets.UTF_8);
    System.out.println("Содержание файла:");
    for (String line : lines) {
        System.out.println(line);
            }
            } catch (IOException e) {
    System.out.println("Ошибка при чтении файла: " + e.getMessage());
            }
        } else {
            System.out.println("Вы выбрали не выводить содержимое файла.");
        }

        scanner.close();
    }
}