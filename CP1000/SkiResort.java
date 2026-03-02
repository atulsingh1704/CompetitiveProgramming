import java.util.*;
public class SkiResort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int a[]=new int [n];
            long k=sc.nextLong();
            long q=sc.nextLong();
            long count=0;
            
            long sum=0;
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextInt();
                
            }
            for(int i=0;i<n;i++)
            {
                if(a[i]<=q)
                {
                    count++;
                }
                else
                {
                    
                    if(count>=k)
                     {
                       
                        sum+=((count-k+1)*(count-k+2))/2;
                       
                     }
                     count=0;
                }
                
            }
            if(count>=k)
            {sum+=((count-k+1)*(count-k+2))/2;}
            System.out.println(sum);
        }
;
    }
    
}
