import java.util.*;
public class TrafficLight {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int l=sc.nextInt();
            char c = sc.next().charAt(0);
            String s=sc.next();
            s=s+s;
                int dist=-1;
            
                int maxChainLength=Integer.MIN_VALUE;
                for(int i=2*l-1;i>=0;i--)
                {
                    if(s.charAt(i)=='g')
                    {
                        dist=i;
                    }
                   if(s.charAt(i)==c)
                    {
                         maxChainLength=Math.max(maxChainLength,dist-i);
                        
                       
                     }
                       
                    }   
                
               System.out.println(maxChainLength);


            }
            

        }
    }

