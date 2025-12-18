package threads;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class Task4SearchAndFilter {

    private static boolean merged = false;

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Директория: ");
        Path dir = Paths.get(scanner.nextLine());
        System.out.print("Слово для поиска: ");
        String word = scanner.nextLine();

        File mergedFile = new File("merged.txt");

        Thread search = new Thread(() -> {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(mergedFile))) {
                Files.walk(dir)
                        .filter(Files::isRegularFile)
                        .forEach(path -> {
                            try {
                                List<String> lines = Files.readAllLines(path);
                                for (String line : lines) {
                                    if (line.contains(word)) {
                                        bw.write(line);
                                        bw.newLine();
                                    }
                                }
                            } catch (IOException ignored) {}
                        });
            } catch (IOException e) {
                e.printStackTrace();
            }
            synchronized (Task4SearchAndFilter.class) {
                merged = true;
                Task4SearchAndFilter.class.notifyAll();
            }
        });

        Thread filter = new Thread(() -> {
            synchronized (Task4SearchAndFilter.class) {
                while (!merged) {
                    try {
                        Task4SearchAndFilter.class.wait();
                    } catch (InterruptedException ignored) {}
                }
            }

            try {
                List<String> banned = Files.readAllLines(Paths.get("banned.txt"));
                List<String> lines = Files.readAllLines(mergedFile.toPath());

                try (BufferedWriter bw = new BufferedWriter(new FileWriter("cleaned.txt"))) {
                    for (String line : lines) {
                        for (String ban : banned) {
                            line = line.replace(ban, "***");
                        }
                        bw.write(line);
                        bw.newLine();
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        search.start();
        filter.start();

        search.join();
        filter.join();

        System.out.println("Обработка завершена");
    }
}
