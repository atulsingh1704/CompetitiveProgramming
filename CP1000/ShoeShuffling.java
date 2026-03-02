import java.util.*;
public class ShoeShuffling {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int series[]=new int[n];
            int[] s=new int[n];
            for(int i=0;i<n;i++)
            {
                s[i]=sc.nextInt();
                series[i]=i+1;
            }
            if(n==1)
            {
                System.out.println(-1);
                continue;
            }
            boolean flag=true;
            for(int i=0;i<n-1;i++)
            {
                if(s[i]==s[i+1])
                {
                    flag=true;
                    int temp=series[i];
                    series[i]=series[i+1];
                    series[i+1]=temp;
                    
                }
               
                
            }
            for(int i=0;i<n;i++)
            {
                if(series[i]==i+1)
                {
                    flag=false;
                }
            }
            if (flag) {
                for(int i=0;i<n;i++)
                     {
                        System.out.print(series[i]+" ");
                    }
                    System.out.println();
            }
            else
            {
                System.out.println(-1);
            }
            
            

        }
    }
}
