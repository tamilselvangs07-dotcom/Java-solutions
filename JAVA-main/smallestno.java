import java.util.Scanner;

class smallestno {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int third = Integer.MAX_VALUE;

        for (int i = 0; i < 5; i++) {

            if (a[i] < first) {
                third = second;
                second = first;
                first = a[i];
            }
            else if (a[i] < second && a[i] != first) {
                third = second;
                second = a[i];
            }
            else if (a[i] < third && a[i] != second && a[i] != first) {
                third = a[i];
            }
        }

        System.out.println("Third smallest number: " + third);
    }
}