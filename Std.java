import java.util.Scanner;

public class Std {
       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = sc.nextInt();
        int[] a = new int[n+1];
        int[] b = new int[n+1];
        int t=0,i,j,s=0;
        System.out.println("Enter the Array values:");
        for(i=0;i<n;i++){
                a[i] = sc.nextInt();
        }  
        for(i=0;i<n;i++){
                for(j=i+1;j<n;j++){
                        if(a[i]>a[j]){
                                t=a[i];
                                a[i]=a[j];
                                a[j]=t;
                        }      
                }

        }
        System.out.println("Sorted array:");
        for(i=0;i<n;i++){
                System.out.println(a[i]);
        }
        for(i=0;i<n;i++){
                        if(a[i]!=a[i+1]){
                                b[s]=a[i];
                                s++;
                        }
}
System.out.println("Arrays:");
for(i=0;i<s;i++){
        System.out.println(b[i]);
}
System.out.println("The second Largest number is:"+b[s-2]);
}

}