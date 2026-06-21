import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Practice19 {

    public static void bubbleSort(int[] array, boolean ascending) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (ascending) {
                    if (array[j] > array[j + 1]) {
                        int temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;
                    }
                } else {
                    if (array[j] < array[j + 1]) {
                        int temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int size = Integer.parseInt(scanner.nextLine());

        System.out.print("Введіть мінімальну межу діапазону: ");
        int min = Integer.parseInt(scanner.nextLine());
        System.out.print("Введіть максимальну межу діапазону: ");
        int max = Integer.parseInt(scanner.nextLine());

        if (min > max) {
            System.out.println("Помилка: мінімальна межа не може бути більшою за максимальну!");
            return;
        }

        System.out.println("Оберіть спосіб сортування:");
        System.out.println("1. За зростанням");
        System.out.println("2. За спаданням");
        System.out.print("Ваш вибір (1 або 2): ");
        int choice = Integer.parseInt(scanner.nextLine());
        boolean ascending = (choice != 2);

        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt((max - min) + 1) + min;
        }

        System.out.println("\nМасив ДО сортування:");
        if (size <= 100) {
            System.out.println(Arrays.toString(array));
        } else {
            System.out.println(Arrays.toString(Arrays.copyOf(array, 100)) + " ... [показано перші 100 елементів]");
        }

        LocalTime startTime = LocalTime.now();
        bubbleSort(array, ascending);
        LocalTime endTime = LocalTime.now();

        Duration duration = Duration.between(startTime, endTime);
        long millis = duration.toMillis();
        long nanos = duration.toNanos();

        System.out.println("\nМасив ПІСЛЯ сортування:");
        if (size <= 100) {
            System.out.println(Arrays.toString(array));
        } else {
            System.out.println(Arrays.toString(Arrays.copyOf(array, 100)) + " ... [показано перші 100 елементів]");
        }

        System.out.println("\n------------------------------------------------");
        System.out.printf("Було відсортовано %d елементів.%n", size);
        System.out.println("Тривалість виконання сортування:");
        System.out.println("В мілісекундах: " + millis + " мс");
        System.out.println("В наносекундах: " + nanos + " нс");
        System.out.println("------------------------------------------------");

        scanner.close();
    }
}