import java.util.*;
public class VasilijeinCrack {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            long n=sc.nextLong();
            long k=sc.nextLong();
            long x=sc.nextLong();
            long p=(k*(k+1))/2;
            long q=(n*(n+1))/2-((n-k)*(n-k+1))/2;
            if(x>=p && x<=q)
            {
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }

        }
    }
    
}
