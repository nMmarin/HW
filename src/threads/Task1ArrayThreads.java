package threads;

import java.util.Arrays;
import java.util.Random;

public class Task1ArrayThreads {

    private static int[] array;
    private static boolean filled = false;

    public static void main(String[] args) throws InterruptedException {

        array = new int[10];

        Thread filler = new Thread(() -> {
            Random rnd = new Random();
            for (int i = 0; i < array.length; i++) {
                array[i] = rnd.nextInt(100);
            }
            synchronized (Task1ArrayThreads.class) {
                filled = true;
                Task1ArrayThreads.class.notifyAll();
            }
        });

        Thread sumThread = new Thread(() -> {
            synchronized (Task1ArrayThreads.class) {
                while (!filled) {
                    try {
                        Task1ArrayThreads.class.wait();
                    } catch (InterruptedException e) {
                        return;
                    }
                }
            }
            int sum = Arrays.stream(array).sum();
            System.out.println("Сумма: " + sum);
        });

        Thread avgThread = new Thread(() -> {
            synchronized (Task1ArrayThreads.class) {
                while (!filled) {
                    try {
                        Task1ArrayThreads.class.wait();
                    } catch (InterruptedException e) {
                        return;
                    }
                }
            }
            double avg = Arrays.stream(array).average().orElse(0);
            System.out.println("Среднее: " + avg);
        });

        filler.start();
        sumThread.start();
        avgThread.start();

        filler.join();
        sumThread.join();
        avgThread.join();

        System.out.println("Массив: " + Arrays.toString(array));
    }
}
