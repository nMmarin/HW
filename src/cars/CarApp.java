package cars;

import java.util.*;
import java.util.stream.Collectors;

public class CarApp {

    public static void main(String[] args) {

        List<Car> cars = List.of(
                new Car("Toyota Camry", 2018, 18000, "Белый"),
                new Car("BMW X5", 2021, 55000, "Черный"),
                new Car("Audi A6", 2019, 42000, "Серый"),
                new Car("Lada Vesta", 2020, 12000, "Белый"),
                new Car("Tesla Model 3", 2022, 48000, "Красный")
        );

        System.out.println("=== Все автомобили ===");
        cars.forEach(System.out::println);

        System.out.println("\n=== Автомобили белого цвета ===");
        showByColor(cars, "Белый");

        System.out.println("\n=== Автомобили дороже 40000 ===");
        showMoreExpensiveThan(cars, 40000);

        System.out.println("\n=== Автомобили с 2019 по 2021 ===");
        showByYearRange(cars, 2019, 2021);
    }

    // Показ по цвету
    private static void showByColor(List<Car> cars, String color) {
        cars.stream()
                .filter(c -> c.getColor().equalsIgnoreCase(color))
                .forEach(System.out::println);
    }

    // Показ дороже заданной цены
    private static void showMoreExpensiveThan(List<Car> cars, double price) {
        cars.stream()
                .filter(c -> c.getPrice() > price)
                .forEach(System.out::println);
    }

    // Показ по диапазону годов
    private static void showByYearRange(List<Car> cars, int from, int to) {
        cars.stream()
                .filter(c -> c.getYear() >= from && c.getYear() <= to)
                .forEach(System.out::println);
    }
}
