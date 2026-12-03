import java.util.Scanner;
public class Student{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] a = new int[10];
    int t=0;
    System.out.println("Enter the Array values:");
    for(int i=0;i<5;i++){
        a[i] = sc.nextInt();
    }
    System.out.println("The sum of values is:");
    for(int i=0;i<6;i++){
        t=t+a[i];
    }
    System.out.println(t);
}    
}
