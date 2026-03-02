import java.util.*;
public class BeautifulArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            long k=sc.nextLong();
            long b=sc.nextLong();
            long s=sc.nextLong();
            long minSumAllowed=b*k;
            long maxSumAllowed=b*k+(n)*(k-1);
            if(s<minSumAllowed||s> maxSumAllowed)
            {
                System.out.println(-1);
                continue;
            }
            long a[]=new long[n];

            a[0]=b*k;
            s-=a[0];
            for (int i = 0; i <n; i++) {
                long add = Math.min(s, k - 1);
                a[i] += add;
                s -= add;
            }
            for (long num : a) {
                System.out.print(num + " ");
            }
            System.out.println();


        }
        sc.close();
    }
}
