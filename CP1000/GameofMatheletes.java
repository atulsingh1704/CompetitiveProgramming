import java.util.*;
public class GameofMatheletes {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int k=sc.nextInt();
            int a[]=new int[n];
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextInt();
            }
            Arrays.sort(a);
            int left=0;
            int right=n-1;
            int count=0;
            while(left<right)
            {
                if(a[left]+a[right]==k)
                {
                    count++;
                    left++;
                    right--;
                }
                else if(a[left]+a[right]>k)
                {
                    right--;
                }
                else 
                {
                    left++;
                }
            }
            System.out.println(count);
        }
    }
}
