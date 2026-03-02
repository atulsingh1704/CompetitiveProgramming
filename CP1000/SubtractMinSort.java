import java.util.*;
public class SubtractMinSort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
        int n=sc.nextInt();
        int a[]=new int [n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int dif=0;
        boolean flag=true;
        for(int i=0;i<n-1;i++)
        {
            int c=Math.min(a[i+1],a[i]);
            a[i+1]=a[i+1]-c;
            a[i]=a[i]-c;
        }
        for(int i=0;i<n-1;i++)
        {
            if(a[i]!=0)
            {
                flag=false;
                break;
            }
        }
        if(flag==true)
        {
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
}
