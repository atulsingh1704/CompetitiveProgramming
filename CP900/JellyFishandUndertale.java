import java.util.*;
public class JellyFishandUndertale {
    public static void main(String[] args) {
        
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0)
    {
        long a=sc.nextLong();
        long b=sc.nextLong();
        int n=sc.nextInt();
        long x[]=new long[n];
        long sum=b;
        for(int i=0;i<n;i++)
        {
            x[i]=sc.nextLong();
            if(x[i]>=a)
            {
                sum+=a-1;
            }
            else{
                sum+=x[i];
            }
        }
        System.out.println(sum);
    }
}
    
}
