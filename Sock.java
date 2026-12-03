import java.util.Scanner;

public class Sock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size:");
        int n = sc.nextInt();
        int i,j,t=0,s=0;
        int[] a = new int[n+10];
        System.out.println("Enter the array elements:");
        for(i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        System.out.println("Sorted Array");
        for(i=0;i<n;i++){
            for(j=i+1;j<n;j++){
                if(a[i]>a[j]){
                    t=a[i];
                    a[i]=a[j];
                    a[j]=t;
                }
            }
            System.out.println(a[i]);
        }
        for(i=0;i<n;i++){
            if(a[i]==a[i+1]){
                s++;
                i=i+2;
            }
        }
        System.out.println("The pair is:"+(s+1));
    }
}
