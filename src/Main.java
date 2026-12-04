import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
    }

    private static void task1() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите число: ");
        int n = sc.nextInt();

        if (n%2==0) {
            System.out.println("Число четное");
        }  else{
            System.out.println("Число нечетное");
        }
    }

    private static void task2() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите температуру: ");
        int t = sc.nextInt();

        if (t > -5){
            System.out.println("Warm");
        } else if (t <= -5 && t > -20) {
            System.out.println("Normal");
        } else if (t <= -20) {
            System.out.println("Cold");
        } else {
            System.out.println("Введена температура не из диапазона");
        }
    }

    private static void task3() {
        for (int i = 10; i <= 20; i++) {
            int result = i*i;
            System.out.println(result);
        }
    }

    private static void task4() {
        int i = 0;
        while (i < 92) {
            i += 7;
            System.out.println(i);
        }
    }

    private static void task5() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите любое целое положительное число: ");
        int n = sc.nextInt();

        while (n < 1){
            System.out.print("Введено неверное число. Введите повторно: ");
            n = sc.nextInt();
        }

        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
    }

}