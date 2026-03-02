import java.util.*;
import java.lang.*;
public class Permutation {
    public static int gcd(int a, int b) {
        
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0)
    {
        int n=sc.nextInt();
        int p[]=new int[n];
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            p[i]=sc.nextInt();
            a[i]=Math.abs(p[i]-(i+1));
        }
        

        int freq=a[0];
        for(int i=1;i<n;i++)
        {
            freq=Permutation.gcd(a[i],freq);
         }
        System.out.println(freq);
    }
}
}
    

