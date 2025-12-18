package files;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Task4WriteArray {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Путь к файлу: ");
        String path = scanner.nextLine();

        System.out.print("Введите числа через пробел: ");
        int[] arr = Arrays.stream(scanner.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        BufferedWriter bw = new BufferedWriter(new FileWriter(path));

        // 1 строка — исходный
        bw.write(Arrays.toString(arr));
        bw.newLine();

        // 2 строка — чётные
        bw.write(Arrays.stream(arr).filter(x -> x % 2 == 0)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(" ")));
        bw.newLine();

        // 3 строка — нечётные
        bw.write(Arrays.stream(arr).filter(x -> x % 2 != 0)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(" ")));
        bw.newLine();

        // 4 строка — перевёрнутый
        for (int i = arr.length - 1; i >= 0; i--) {
            bw.write(arr[i] + " ");
        }

        bw.close();
        System.out.println("Данные записаны в файл");
    }
}
