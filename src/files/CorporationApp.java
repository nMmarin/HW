package files;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class CorporationApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Employee> employees = new ArrayList<>();
    private static String filePath;

    public static void main(String[] args) throws IOException {

        System.out.print("Введите путь к файлу сотрудников: ");
        filePath = scanner.nextLine();

        loadFromFile();

        while (true) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> editEmployee();
                case 3 -> deleteEmployee();
                case 4 -> searchByLastName();
                case 5 -> filterByAgeOrLetter();
                case 6 -> saveToFile();
                case 0 -> {
                    saveToFile();
                    System.out.println("Выход из программы");
                    return;
                }
                default -> System.out.println("Неверный пункт меню");
            }
        }
    }

    // ===== МЕНЮ =====
    private static void printMenu() {
        System.out.println("""
                
                ==== КОРПОРАЦИЯ ====
                1. Добавить сотрудника
                2. Редактировать сотрудника
                3. Удалить сотрудника
                4. Поиск по фамилии
                5. Фильтр по возрасту или букве
                6. Сохранить в файл
                0. Выход
                """);
    }

    // ===== ДОБАВЛЕНИЕ =====
    private static void addEmployee() {
        System.out.print("Имя: ");
        String firstName = scanner.nextLine();
        System.out.print("Фамилия: ");
        String lastName = scanner.nextLine();
        System.out.print("Возраст: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Должность: ");
        String position = scanner.nextLine();

        employees.add(new Employee(firstName, lastName, age, position));
        System.out.println("Сотрудник добавлен");
    }

    // ===== РЕДАКТИРОВАНИЕ =====
    private static void editEmployee() {
        showAll();
        System.out.print("Введите номер сотрудника: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;

        if (index < 0 || index >= employees.size()) {
            System.out.println("Неверный номер");
            return;
        }

        System.out.print("Новое имя: ");
        String firstName = scanner.nextLine();
        System.out.print("Новая фамилия: ");
        String lastName = scanner.nextLine();
        System.out.print("Новый возраст: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Новая должность: ");
        String position = scanner.nextLine();

        employees.set(index, new Employee(firstName, lastName, age, position));
        System.out.println("Данные обновлены");
    }

    // ===== УДАЛЕНИЕ =====
    private static void deleteEmployee() {
        showAll();
        System.out.print("Введите номер для удаления: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;

        if (index >= 0 && index < employees.size()) {
            employees.remove(index);
            System.out.println("Сотрудник удалён");
        } else {
            System.out.println("Неверный номер");
        }
    }

    // ===== ПОИСК =====
    private static void searchByLastName() throws IOException {
        System.out.print("Введите фамилию: ");
        String lastName = scanner.nextLine();

        List<Employee> result = employees.stream()
                .filter(e -> e.getLastName().equalsIgnoreCase(lastName))
                .collect(Collectors.toList());

        showAndSaveResult(result);
    }

    // ===== ФИЛЬТР =====
    private static void filterByAgeOrLetter() throws IOException {
        System.out.print("Введите возраст или букву: ");
        String input = scanner.nextLine();

        List<Employee> result;

        if (Character.isDigit(input.charAt(0))) {
            int age = Integer.parseInt(input);
            result = employees.stream()
                    .filter(e -> e.getAge() == age)
                    .collect(Collectors.toList());
        } else {
            char letter = input.toUpperCase().charAt(0);
            result = employees.stream()
                    .filter(e -> e.getLastName().toUpperCase().charAt(0) == letter)
                    .collect(Collectors.toList());
        }

        showAndSaveResult(result);
    }

    // ===== ВСПОМОГАТЕЛЬНЫЕ =====
    private static void showAll() {
        for (int i = 0; i < employees.size(); i++) {
            System.out.println((i + 1) + ". " + employees.get(i));
        }
    }

    private static void showAndSaveResult(List<Employee> list) throws IOException {
        if (list.isEmpty()) {
            System.out.println("Ничего не найдено");
            return;
        }

        list.forEach(System.out::println);

        System.out.print("Сохранить результат в файл? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            saveListToFile(list);
        }
    }

    // ===== ФАЙЛЫ =====
    private static void saveToFile() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filePath));
        for (Employee e : employees) {
            bw.write(e.toFileString());
            bw.newLine();
        }
        bw.close();
        System.out.println("Список сохранён");
    }

    private static void saveListToFile(List<Employee> list) throws IOException {
        System.out.print("Путь для сохранения: ");
        String path = scanner.nextLine();

        BufferedWriter bw = new BufferedWriter(new FileWriter(path));
        for (Employee e : list) {
            bw.write(e.toFileString());
            bw.newLine();
        }
        bw.close();
        System.out.println("Результат сохранён");
    }

    private static void loadFromFile() throws IOException {
        File file = new File(filePath);
        if (!file.exists()) return;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;
        while ((line = br.readLine()) != null) {
            employees.add(Employee.fromFileString(line));
        }
        br.close();

        System.out.println("Сотрудники загружены: " + employees.size());
    }
}
