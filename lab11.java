import java.util.*;
import java.util.stream.Collectors;

public class lab11 {
    public static void main(String[] args) {
        // Создаем исходный список чисел
        List<Integer> numbers = Arrays.asList(1, -2, 3, -4, 5);

        // А. Отфильтровать только положительные числа
        List<Integer> positiveNumbers = numbers.stream()
            .filter(n -> n > 0)
            .collect(Collectors.toList());

        // Отфильтровать положительные числа и возвести их в квадрат
        List<Integer> positiveSquares = numbers.stream()
            .filter(n -> n > 0)
            .map(n -> n * n)
            .collect(Collectors.toList());

        // Отфильтровать отрицательные числа
        List<Integer> negativeNumbers = numbers.stream()
            .filter(n -> n < 0)
            .collect(Collectors.toList());

// Возвести их в квадрат
        List<Integer> squaredNumbers = positiveNumbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());  

        // Собрать все в один список
        List<Integer> resultList = new ArrayList<>();
        resultList.addAll(negativeNumbers);
        resultList.addAll(positiveSquares);

        // Вывод исходного списка
        System.out.println("Исходный список: " + numbers);
        // Вывод отфильтрованных положительных чисел
        System.out.println("Отфильтрованные положительные числа: " + positiveNumbers);
        // Квадраты положительных чисел
        System.out.println("Квадраты положительных чисел: " + squaredNumbers);

        // Общий список
        System.out.println("Общий список: " + resultList);
    }
}