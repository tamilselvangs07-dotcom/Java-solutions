import java.util.Scanner;

class Secondlargest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        int max = a[0];
        int second = a[0];

        for (int i = 0; i < 5; i++) {

            if (a[i] > max) {
                second = max;
                max = a[i];
            }
            else if (a[i] > second && a[i] != max) {
                second = a[i];
            }
        }

        System.out.println("Second largest: " + second);
    }
}