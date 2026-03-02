import java.util.*;
public class Raspberries
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int k=sc.nextInt();
            int a[]=new int[n];
            int count=0;
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextInt();
            }
            int minMoves=Integer.MAX_VALUE;
            boolean flag=false;
            for(int i=0;i<n;i++)
                 {
                    if(a[i]%k==0 )
                    {
                        System.out.println(0);
                        flag=true;
                        break;
                    }
                   minMoves=Math.min(minMoves, k-(a[i]%k));
                }
            if(k!=4 &&flag==false)
            {
                
                System.out.println(minMoves);
            }
            else if(flag==false){
                for(int i=0;i<n;i++)
                {
                     if(a[i]%2==0)
                     {
                    count++;
                     }
                    if(a[i]%k==0 )
                      {
                    System.out.println(0);
                    break;
                    }
                  }
                    if(count>=2)
                        {
                    System.out.println(0);
                        }
                    else if(count==1)
                     {
                
                         System.out.println(1);
                      }
                         else
                        {
                           System.out.println(Math.min(minMoves, 2));
                        }
            }

            
        }
        
    }
}