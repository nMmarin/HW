package lambda;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.function.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== ЗАДАНИЕ 1 =====");

        // 1. Високосный год
        IntPredicate isLeapYear = year -> Year.isLeap(year);
        System.out.println("2024 високосный? " + isLeapYear.test(2024));

        // 2. Количество дней между датами
        BiFunction<LocalDate, LocalDate, Long> daysBetween =
                (d1, d2) -> ChronoUnit.DAYS.between(d1, d2);
        System.out.println("Дней между 01.01.2024 и 31.12.2024: " +
                daysBetween.apply(LocalDate.of(2024,1,1),
                        LocalDate.of(2024,12,31)));

        // 3. Количество полных недель
        BiFunction<LocalDate, LocalDate, Long> weeksBetween =
                (d1, d2) -> ChronoUnit.WEEKS.between(d1, d2);
        System.out.println("Полных недель: " +
                weeksBetween.apply(LocalDate.of(2024,1,1),
                        LocalDate.of(2024,12,31)));

        // 4. День недели
        Function<LocalDate, DayOfWeek> dayOfWeek =
                date -> date.getDayOfWeek();
        System.out.println("20.07.1969 был: " +
                dayOfWeek.apply(LocalDate.of(1969,7,20)));

        System.out.println("\n===== ЗАДАНИЕ 2 =====");

        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(3, 4);

        BiFunction<Fraction, Fraction, Double> sum =
                (a, b) -> a.value() + b.value();

        BiFunction<Fraction, Fraction, Double> diff =
                (a, b) -> a.value() - b.value();

        BiFunction<Fraction, Fraction, Double> mul =
                (a, b) -> a.value() * b.value();

        BiFunction<Fraction, Fraction, Double> div =
                (a, b) -> a.value() / b.value();

        System.out.println("Сумма: " + sum.apply(f1, f2));
        System.out.println("Разница: " + diff.apply(f1, f2));
        System.out.println("Произведение: " + mul.apply(f1, f2));
        System.out.println("Деление: " + div.apply(f1, f2));

        System.out.println("\n===== ЗАДАНИЕ 3 =====");

        Integer[] nums = { 10, 3, 25, 7 };

        Function<Integer[], Integer> maxOfFour =
                arr -> Arrays.stream(arr).max(Integer::compare).get();

        Function<Integer[], Integer> minOfFour =
                arr -> Arrays.stream(arr).min(Integer::compare).get();

        System.out.println("Максимум: " + maxOfFour.apply(nums));
        System.out.println("Минимум: " + minOfFour.apply(nums));

        System.out.println("\n===== ЗАДАНИЕ 4 =====");

        int[] array = { -5, -2, 0, 3, 7, 10 };

        // 1. Равно числу
        System.out.println("Равно 3: " +
                sumByCondition(array, x -> x == 3));

        // 2. Не в диапазоне
        int A = 0, B = 5;
        System.out.println("Не в диапазоне [0;5]: " +
                sumByCondition(array, x -> x < A || x > B));

        // 3. Положительные
        System.out.println("Положительные: " +
                sumByCondition(array, x -> x > 0));

        // 4. Отрицательные
        System.out.println("Отрицательные: " +
                sumByCondition(array, x -> x < 0));
    }

    // Метод с лямбдой как параметром
    public static int sumByCondition(int[] arr, IntPredicate condition) {
        int sum = 0;
        for (int x : arr) {
            if (condition.test(x)) {
                sum += x;
            }
        }
        return sum;
    }
}

// Класс дроби
class Fraction {
    double a, b;

    Fraction(double a, double b) {
        this.a = a;
        this.b = b;
    }

    double value() {
        return a / b;
    }
}
