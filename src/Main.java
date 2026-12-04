import  java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
    }

    private static void task1(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число b: ");
        int b = scanner.nextInt();

        System.out.print("Введите число c: ");
        int c = scanner.nextInt();

        int a = 4 * (b+c-1)/2;

        System.out.println("Число а = " + a);
    }

    private static void task2(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите двух значное число n: ");
        int n = scanner.nextInt();

        int a = n/10;
        int b = n%10;
        int Sum = a+b;

        System.out.println("Сумма чисел: " + Sum);
    }

    private static void task3(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите двух значное число n: ");
        int n = scanner.nextInt();

        int a = n/100;
        int b = n/10%10;
        int c = n%10;
        int Sum = a+b+c;

        System.out.println("Сумма чисел: " + Sum);
    }

    private static void task4(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число с дробью: ");
        double n =  scanner.nextDouble();

        int n1;

        if (n - (int)n < 0.50) {
            n1 = (int) n;
        } else {
            n1 = (int) n + 1;
        }

        System.out.println("Округленное число: " + n1);
    }

    private static void task5(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число q: ");
        int q = scanner.nextInt();

        System.out.print("Ввкдите число w: ");
        int w = scanner.nextInt();

        int div = q/w;
        int mod = q%w;

        System.out.println(q + " / " + w + " = " + div + " остаток " + mod);
    }

    private static void task6(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите а: ");
        int a = scanner.nextInt();

        System.out.print("Введите b: ");
        int b = scanner.nextInt();

        int c = a;
        a = b;
        b = c;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}