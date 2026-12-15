package homework4;

import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Выберите номер задания (1–7): ");
        int taskNumber = sc.nextInt();

        while (taskNumber < 1 || taskNumber > 7) {
            System.out.print("Введите номер от 1 до 7: ");
            taskNumber = sc.nextInt();
        }

        int[] arr;
        if (taskNumber == 7) {
            arr = createDigitArray(sc);
        } else {
            arr = createArray(sc);
        }

        System.out.println("Заданный массив: " + Arrays.toString(arr));

        switch(taskNumber) {
            case 1 -> task1(arr);
            case 2 -> task2(arr);
            case 3 -> task3(arr);
            case 4 -> task4(arr);
            case 5 -> task5(arr);
            case 6 -> task6(arr);
            case 7 -> {
                int[] result = task7(arr);
                System.out.println("После прибавления 1: " + Arrays.toString(result));
            }
        }


        /*int[] arr = crateArray(sc);
        System.out.println("Заданный массив: " + Arrays.toString(arr));

        task1(arr);
        task2(arr);
        task3(arr);
        task4(arr);
        task5(arr);
        task6(arr);
        task7();*/
    }

    private static int[] createArray(Scanner sc) {
        System.out.print("Введите размер массива: ");
        int size = sc.nextInt();

        while (size <= 0) {
            System.out.print("Введите размер больше нуля: ");
            size = sc.nextInt();
        }

        int[] arr = new int[size];

        System.out.print("Выберите метод заполнения массива (1 - вручную, 2 - случайно): ");
        int choice = sc.nextInt();

        while (choice != 1 && choice != 2) {
            System.out.print("Введите 1 или 2: ");
            choice = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            if (choice == 1) {
                System.out.print("Введите элемент массива под номером " + (i+1) + ": ");
                arr[i] = sc.nextInt();
            } else if (choice == 2) {
                arr[i] = (int)(Math.random() * 100);
            }
        }

        return arr;
    }

    private static void task1(int[] arr) {
        System.out.println("Прямой порядок: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();

        System.out.println("Обратный порядок: ");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

    private static void task2(int[] arr) {
        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Минимальный элемент: " + min + ". Максимальный элемент: " + max);
    }

    private static void task3(int[] arr) {
        int min = 0;
        int max = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[min]) {
                min = i;
            }

            if (arr[i] > arr[max]) {
                max = i;
            }
        }

        System.out.println("Индекс минимального элемента: " + min + ". Индекс максимального элемента: " + max);
    }

    private static void task4(int[] arr) {
        int zero = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                zero++;
            }
        }

        if (zero > 0){
            System.out.println("Количество нулевых элементов: " + zero);
        } else {
            System.out.println("Нулевых элементов нет");
        }
    }

    private static void task5(int[] arr) {
        for (int i = 0; i < arr.length / 2; i++) {
            int index = arr.length - 1 - i;
            int temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }

        System.out.println("Измененный массив: " + Arrays.toString(arr));
    }

    private static void task6(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] <= arr[i-1]) {
                System.out.println("Массив не является возрастающей последовательностью");
                return;
            }
        }

        System.out.println("Массив является возрастающей последовательностью");
    }

    private static int[] createDigitArray(Scanner sc) {
        System.out.print("Введите размер массива для задания 7: ");
        int size = sc.nextInt();

        while (size <= 0) {
            System.out.println("Введите размер больше нуля: ");
            size = sc.nextInt();
        }

        System.out.print("Выберите метод заполнения массива (1 - вручную, 2 - случайно): ");
        int choice = sc.nextInt();

        while (choice != 1 && choice != 2) {
            System.out.print("Введите 1 или 2: ");
            choice = sc.nextInt();
        }

        int[] arr = new int[size];

        for (int i = 0; i < arr.length; i++) {
            int minDigit = 0;

            if (i == 0 && arr.length > 1) {
                minDigit = 1;
            }

            if (choice == 2) {
                arr[i] = minDigit + (int) (Math.random() * (10 - minDigit));
            } else {
            System.out.print("Элемент [" + i + "], введите цифру от " + minDigit + " до 9: ");
            arr[i] = sc.nextInt();

                while (arr[i] < minDigit || arr[i] > 9) {
                    System.out.print("Неверное число. Введите цифру от " + minDigit + " до 9: ");
                    arr[i] = sc.nextInt();
                }
            }
        }

        return arr;
    }

    private static int[] task7(int[] numbers) {
        int[] result = numbers.clone();

        for (int i = result.length - 1; i >= 0; i--) {
            if (result[i] < 9) {
                result[i]++;
                return result;
            }

            result[i] = 0;
        }

        int[] longerResult = new int[result.length + 1];
        longerResult[0] = 1;
        return longerResult;
    }
}
