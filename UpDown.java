import java.util.Scanner;

public class UpDown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String p = sc.next();

        int l = 0, v = 0;
        for (int i = 0; i < n; i++) {
            if (p.charAt(i) == 'U') {
                l++;
                if (l == 0)
                     v++;
            } else {
                l--;
            }
        }

        System.out.println(v);
    }
}
