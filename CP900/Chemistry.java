import java.util.*;
public class Chemistry{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int k=sc.nextInt();
            int f[]=new int [26];
            int count1=0;
            String s=sc.next();
            
            for(int i=0;i<n;i++)
            {
                f[s.charAt(i) - 'a']++;
            }
            int sum=0;
            for(int f1:f)
            {
                sum+=f1;
                if(f1%2!=0)
                {
                    count1++;
                }
            }

            if(count1-k<=1)
            {
                System.out.println("YES");
            }else// if((k-count1)%2==0)
            {
                System.out.println("NO");
            }
    }
 }
}