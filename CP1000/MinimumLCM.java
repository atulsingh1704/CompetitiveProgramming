import java.util.*;
public class MinimumLCM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
        long n=sc.nextLong();
            
            if(n%2==0)
            {
                System.out.println(n/2+" "+n/2);
            }
            else
            {  long minimumLCM=Long.MAX_VALUE;
                
               long l1=n-1;
               
               
              long LCM=Long.MAX_VALUE;
                for(long i=2;i*i<=n;i++)
                {
                   // System.out.print(n-i+" ");
                    if(n%i==0)
                    {
                      LCM=n-n/i;
                      break;
                    }
                 
                // System.out.print(LCM+" ");
                    
                }
               minimumLCM= Math.min(l1,LCM);

                System.out.println(n-minimumLCM+" "+minimumLCM);
            }
        }
    }
   
}
