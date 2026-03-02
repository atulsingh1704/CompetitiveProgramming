import java.util.Scanner;

public class BuyingTorches {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0)
    {
        long x=sc.nextInt();
        long y=sc.nextInt();
        long k=sc.nextInt();
        long sticksRequired=k*y+k -1;
        long sticksGainedperrTrade=x-1;

        long moves=0;
       moves+=ceil(sticksRequired,sticksGainedperrTrade);
         moves+=k;
        System.out.println(moves);
    }
}
public static long ceil(long a, long b)
{
    return (a+b-1)/b;
}
    
}

    