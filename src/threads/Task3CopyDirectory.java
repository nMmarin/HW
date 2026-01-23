package threads;

import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class Task3CopyDirectory {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Исходная директория: ");
        Path src = Paths.get(scanner.nextLine());
        System.out.print("Новая директория: ");
        Path dest = Paths.get(scanner.nextLine());

        Thread copyThread = new Thread(() -> {
            try {
                Files.walk(src).forEach(path -> {
                    try {
                        Path target = dest.resolve(src.relativize(path));
                        if (Files.isDirectory(path)) {
                            Files.createDirectories(target);
                        } else {
                            Files.copy(path, target, StandardCopyOption.REPLACE_EXISTING);
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        copyThread.start();

        try {
            copyThread.join();
        } catch (InterruptedException ignored) {}

        System.out.println("Копирование завершено");
    }
}
