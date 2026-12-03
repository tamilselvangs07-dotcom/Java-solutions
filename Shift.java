import java.util.Scanner;

public class Shift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the n value:");
        int n = sc.nextInt();
        System.out.println("Enter the r value:");
        int r = sc.nextInt();
        System.out.println("Left Shift:"+(n<<r));
        System.out.println("Right Shift:"+(n>>r));
    }
}