import java.util.*;
public class BalancedRound {
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
    
            int n=sc.nextInt();
            long k=sc.nextLong();
            long a[]=new long[n];
            int count=1,p=0;
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextLong();
            }
            Arrays.sort(a);
            if(n==1)
            {
                System.out.println(0);
                continue;
            }
            for(int i=0;i<n;i++)
            {
                if(i>0)
                {
                    if(Math.abs(a[i]-a[i-1])<=k)
                    {
                        count++;
                    }
                    else{
                        count=1;
                    }
                    p=Math.max(count,p);
                }
             }
             System.out.println(n-p);
        }
   }
}
