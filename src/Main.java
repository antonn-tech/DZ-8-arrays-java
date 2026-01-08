package app;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // 1. Створюємо масив на 15 елементів
        int[] numbers = new int[15];
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        // 2. Заповнюємо випадковими числами від 1 до 100
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100) + 1;
        }

        // 3. Виводимо початковий вигляд масиву
        System.out.println("Початковий вигляд масиву: " + Arrays.toString(numbers));

        // 4. Сортування вставкою (Insertion Sort)
        for (int i = 1; i < numbers.length; i++) {
            int key = numbers[i];
            int j = i - 1;
            while (j >= 0 && numbers[j] > key) {
                numbers[j + 1] = numbers[j];
                j--;
            }
            numbers[j + 1] = key;
        }

        // 5. Виводимо відсортований масив
        System.out.println("Відсортований масив: " + Arrays.toString(numbers));

        // 6. Запит числа у користувача
        System.out.print("Введіть число для пошуку: ");
        int target = scanner.nextInt();

        // 7. Бінарний пошук (Binary Search)
        int index = -1;
        int left = 0;
        int right = numbers.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (numbers[mid] == target) {
                index = mid;
                break;
            }
            if (numbers[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        // Виведення результату пошуку
        if (index != -1) {
            System.out.println("Індекс числа " + target + " у відсортованому масиві: " + index);
        } else {
            System.out.println("Числа " + target + " немає в масиві.");
        }

        scanner.close();
    }
}