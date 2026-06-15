import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class lab13 {
    public static void main(String[] args) {
        // 1. Создать список (ArrayList) имен студентов и добавить туда 5 имен, одно из которых повторяется
        List<String> studentNames = new ArrayList<>();
        studentNames.add("Ivan");
        studentNames.add("Maria");
        studentNames.add("Peter");
        studentNames.add("Anna");
        studentNames.add("Ivan"); // повторяющееся имя

        // 2. Вывести список на экран
        System.out.println("Список студентов:");
        for (String name : studentNames) {
            System.out.println(name);
        }

        // 3. Передать все элементы из ArrayList в множество (HashSet) для удаления дубликатов
        Set<String> uniqueStudents = new HashSet<>(studentNames);
        System.out.println("\nУникальные студенты:");
        for (String name : uniqueStudents) {
            System.out.println(name);
        }

        // 4. Создать словарь (HashMap), где ключ — имя студента, значение — его итоговый балл
        Map<String, Integer> studentScores = new HashMap<>();
        Random rand = new Random();

        // Заполнить словарь случайными оценками от 1 до 100
        for (String name : uniqueStudents) {
            int score = rand.nextInt(100) + 1; // оценки от 1 до 100
            studentScores.put(name, score);
        }

        // 5. Вывести результаты
        System.out.println("\nИтоговые оценки студентов:");
        for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
            System.out.println("Имя: " + entry.getKey() + ", Балл: " + entry.getValue());
        }
    }
}