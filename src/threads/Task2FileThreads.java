package threads;

import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Task2FileThreads {

    private static boolean fileReady = false;

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Путь к файлу: ");
        String path = scanner.nextLine();

        File source = new File(path);

        Thread writer = new Thread(() -> {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(source))) {
                Random rnd = new Random();
                for (int i = 0; i < 10; i++) {
                    bw.write(String.valueOf(rnd.nextInt(20) + 1));
                    bw.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            synchronized (Task2FileThreads.class) {
                fileReady = true;
                Task2FileThreads.class.notifyAll();
            }
        });

        Thread primes = new Thread(() -> {
            waitFile();
            try {
                processNumbers(source, "primes.txt", Task2FileThreads::isPrime);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Thread factorials = new Thread(() -> {
            waitFile();
            try (BufferedReader br = new BufferedReader(new FileReader(source));
                 BufferedWriter bw = new BufferedWriter(new FileWriter("factorials.txt"))) {

                String line;
                while ((line = br.readLine()) != null) {
                    int n = Integer.parseInt(line);
                    bw.write(n + "! = " + factorial(n));
                    bw.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        writer.start();
        primes.start();
        factorials.start();

        writer.join();
        primes.join();
        factorials.join();

        System.out.println("Файл заполнен, результаты записаны");
    }

    private static void waitFile() {
        synchronized (Task2FileThreads.class) {
            while (!fileReady) {
                try {
                    Task2FileThreads.class.wait();
                } catch (InterruptedException ignored) {}
            }
        }
    }

    private static void processNumbers(File src, String out,
                                       java.util.function.IntPredicate predicate) throws Exception {

        try (BufferedReader br = new BufferedReader(new FileReader(src));
             BufferedWriter bw = new BufferedWriter(new FileWriter(out))) {

            String line;
            while ((line = br.readLine()) != null) {
                int n = Integer.parseInt(line);
                if (predicate.test(n)) {
                    bw.write(String.valueOf(n));
                    bw.newLine();
                }
            }
        }
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    private static BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++)
            result = result.multiply(BigInteger.valueOf(i));
        return result;
    }
}
