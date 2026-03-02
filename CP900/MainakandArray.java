import java.util.*;
public class MainakandArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int a[]=new int[n];
            int min=1000,max=0,mini=-1,maxi=-1;
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextInt();
                if(a[i]<=min)
                {
                    min=a[i];
                    mini=i;
                }
                if(a[i]>max)
                {
                    max=a[i];
                    maxi=i;
                }
            }
            if(mini==0 ||maxi==n-1 )
            {
                System.out.println(max-min);
            }else if(mini-maxi==1)
            {
                System.out.println(max-min);
            }
            else{
                System.out.println(Math.max(a[0]-min,max-a[n-1]));
            }


        }
    }
    
}
