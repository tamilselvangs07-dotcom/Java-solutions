import java.util.Scanner;

class Student {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[10];

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println("Array Elements:");

        for (int i = 0; i < 10; i++) {
            System.out.println(numbers[i]);
        }

        sc.close();
    }
}