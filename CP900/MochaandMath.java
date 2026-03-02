import java.util.*;
public class MochaandMath {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int n=sc.nextInt();
            long a[]=new long[n];
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextLong();
                
        }
       
        boolean check=false;
        for(int i=1;i<n;i++)
            {
              a[0] =a[0]&a[i];
              
          }
          
            System.out.println(a[0]);
         
          
    }
}
}
