package files;

import java.io.*;
import java.util.*;

public class Task3ArraysFromFile {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Путь к файлу: ");
        String path = scanner.nextLine();

        BufferedReader br = new BufferedReader(new FileReader(path));

        String line;
        int globalMax = Integer.MIN_VALUE;
        int globalMin = Integer.MAX_VALUE;
        int globalSum = 0;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(" ");
            int[] arr = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();

            System.out.println("Массив: " + Arrays.toString(arr));

            int max = Arrays.stream(arr).max().getAsInt();
            int min = Arrays.stream(arr).min().getAsInt();
            int sum = Arrays.stream(arr).sum();

            System.out.println("Макс: " + max + " Мин: " + min + " Сумма: " + sum);
            System.out.println();

            globalMax = Math.max(globalMax, max);
            globalMin = Math.min(globalMin, min);
            globalSum += sum;
        }

        br.close();

        System.out.println("=== ОБЩИЕ ДАННЫЕ ===");
        System.out.println("Общий максимум: " + globalMax);
        System.out.println("Общий минимум: " + globalMin);
        System.out.println("Общая сумма: " + globalSum);
    }
}
