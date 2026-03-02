import java.util.*;
public class LuntikandSubsequence {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
           long a[]=new long[n];
           int count0=0,count1=0;
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextLong();
                if(a[i]==0)
                {
                    count0++;
                }
                if(a[i]==1)
                {
                    count1++;
                }

            }
           long p= (long)(count1*Math.pow(2,count0));
            System.out.println(p);
           
           
        }
    }
}
