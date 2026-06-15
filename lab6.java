
    public class lab6 {
    // Приватные поля
    private String title;
    private String author;
    private int year;

    // Конструктор, инициализирующий все поля
    public lab6(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    // Геттеры
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    // Сеттеры
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Метод для отображения информации о книге
    public void displayInfo() {
        System.out.println("Название: " + title);
        System.out.println("Автор: " + author);
        System.out.println("Год издания: " + year);
    }

    // Основной метод для демонстрации работы с объектами
    public static void main(String[] args) {
        // Создаем два объекта Book
        lab6 book1 = new lab6("Война и мир", "Лев Толстой", 1869);
        lab6 book2 = new lab6("Преступление и наказание", "Федор Достоевский", 1866);

        // Вызываем методы displayInfo()
        System.out.println("Информация о первой книге:");
        book1.displayInfo();

        System.out.println("\nИнформация о второй книге:");
        book2.displayInfo();

        // Пример изменения данных
        book1.setYear(1870);
        System.out.println("\nОбновленная информация о первой книге:");
        book1.displayInfo();
    }
}

