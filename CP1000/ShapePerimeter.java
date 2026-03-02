import java.util.*;
public class ShapePerimeter
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int n=sc.nextInt();
            int m=sc.nextInt();
            int x[]=new int [n];
            int y[]=new int[n];
            for(int i=0;i<n;i++)
            {
                x[i]=sc.nextInt();
                y[i]=sc.nextInt();

            }
            int k[][]=new int [n][2];
            int perimeter=0;

            for(int i=0;i<n;i++)
            {
                for(int j=0;j<=n;j++)
                   {
                        if(x[i]-x[j]<m)
                        {

                        }
                         if(y[i]-y[j]<m)
                        {

                        }
                        if(x[i]-x[j]==n)
                        {

                        }
                        if(y[i]-y[j]==n)
                        {
                            
                        }
                        else if
                   }               
            }
            
        }
    }
}