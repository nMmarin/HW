package files;

import java.io.*;
import java.util.Scanner;

public class Task1CompareFiles {
    public static void main(String[] args) throws IOException {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Путь к первому файлу: ");
        String path1 = scanner.nextLine();

        System.out.print("Путь ко второму файлу: ");
        String path2 = scanner.nextLine();

        BufferedReader br1 = new BufferedReader(new FileReader(path1));
        BufferedReader br2 = new BufferedReader(new FileReader(path2));

        String line1, line2;
        int lineNumber = 1;
        boolean equal = true;

        while ((line1 = br1.readLine()) != null
                & (line2 = br2.readLine()) != null) {

            if (!line1.equals(line2)) {
                System.out.println("Несовпадение в строке " + lineNumber);
                System.out.println("Файл 1: " + line1);
                System.out.println("Файл 2: " + line2);
                equal = false;
            }
            lineNumber++;
        }

        if (equal) {
            System.out.println("Файлы совпадают");
        }

        br1.close();
        br2.close();
    }
}
