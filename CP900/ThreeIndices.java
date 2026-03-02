import java.util.*;
public class ThreeIndices {
  

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();          
            int a[]=new int [n+1];
            
            boolean found=false;
            for(int i=1;i<=n;i++)
            {
                a[i]=sc.nextInt();
             }
             for(int i=2;i<=n-1;i++)
            {
                if(a[i]>a[i-1]&&a[i]>a[i+1])
                {
                    System.out.println("YES");
                    System.out.println((i-1)+" "+i+" "+(i+1));
                    found=true;
                    break;
                }
             }
            
         
            if(found==false)
            {
                System.out.println("NO");
            }
        }
    }
}
