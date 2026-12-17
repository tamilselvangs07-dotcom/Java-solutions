import java.util.Scanner;

class leftshift {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, r;

        System.out.println("Enter a number:");
        n = sc.nextInt();

        System.out.println("Enter shift value:");
        r = sc.nextInt();

        System.out.println("Left Shift: " + (n << r));
        System.out.println("Right Shift: " + (n >> r));

    }
}