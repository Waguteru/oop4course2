public class lab4 {

    public static void main(String[] args) {
        // Шаг 1: Создаем массив из 5 целых чисел
        int[] array = {10, 25, 7, 42, 18};

        // Шаг 2: Вывод всех элементов массива
        System.out.println("Элементы массива:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        // Шаг 3: Находим сумму всех элементов
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        System.out.println("Сумма элементов: " + sum);

        // Шаг 4: Находим максимальное значение
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        System.out.println("Максимальное значение: " + max);

        // Шаг 5: Проверка, содержится ли число 42
        boolean contains42 = false;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 42) {
                contains42 = true;
                break;
            }
        }
        if (contains42) {
            System.out.println("Массив содержит число 42");
        } else {
            System.out.println("Массив не содержит число 42");
        }
    }
}
  

