package files;

import java.io.*;
import java.util.Scanner;

public class Task2LongestLine {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к файлу: ");
        String path = scanner.nextLine();

        BufferedReader br = new BufferedReader(new FileReader(path));

        String line;
        String longest = "";
        while ((line = br.readLine()) != null) {
            if (line.length() > longest.length()) {
                longest = line;
            }
        }

        br.close();

        System.out.println("Длина самой длинной строки: " + longest.length());
        System.out.println("Строка: " + longest);
    }
}
