import java.util.ArrayList;
import java.util.Collections;



public class lab8 {
    public static void main(String[] args) {
        // 1. Создаем список для хранения задач
        ArrayList<String> tasks = new ArrayList<>();

        // 2. Добавляем 3 задачи
        tasks.add("Закончить проект");
        tasks.add("Позвонить другу");
        tasks.add("Сделать уборку");
    

        // 3. Выводим все задачи на экран
        System.out.println("Все задачи:");
        for (String task : tasks) {
            System.out.println(task);
        }

        // 4. Удаляем вторую задачу (индекс 1)
        if (tasks.size() >= 2) {
            tasks.remove(1);
        }

        // 5. Проверяем, есть ли задача "Ваша задача"
        if (tasks.contains("Ваша задача")) {
            System.out.println("Задача 'Ваша задача' есть в списке.");
        } else {
            System.out.println("Задача 'Ваша задача' отсутствует в списке.");
        }

        // 6. Сортируем список по алфавиту
        Collections.sort(tasks);

        // Выводим отсортированный список
        System.out.println("\nОтсортированный список задач:");
        for (String task : tasks) {
            System.out.println(task);
        }
    }
}

