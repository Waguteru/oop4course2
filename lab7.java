
    // Абстрактный суперкласс Vehicle
abstract class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void start() {
        System.out.println("Транспортное средство заведено");
    }
}

// Подкласс Car
class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String brand, int year, int numberOfDoors) {
        super(brand, year);
        this.numberOfDoors = numberOfDoors;
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public void start() {
        System.out.println("Автомобиль " + brand + " заведён");
        System.out.println("Количество дверей: " + getNumberOfDoors());
    }
}

// Подкласс Motorcycle
class Motorcycle extends Vehicle {
    public Motorcycle(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void start() {
        System.out.println("Мотоцикл " + brand + " заведён");
    }
}

public class lab7 {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4);
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2018);

        car.start(); // Вывод: Автомобиль Toyota заведён
        motorcycle.start(); // Вывод: Мотоцикл Yamaha заведён
    }
}
