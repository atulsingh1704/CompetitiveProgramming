import java.util.*;
public class AddorDivide {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);;
        int t=sc.nextInt();
        while(t-->0)
        {
            int a=sc.nextInt();
            int b=sc.nextInt();
            int minMoves=Integer.MAX_VALUE,countMoves=0;
            int start = (b == 1 ? 1 : 0);
            
            for(int i=start;i<=30;i++)
            {    
                
                //  int log=(int)(Math.log(a)/Math.log(b+i));
                //  countMoves=i+log+1;
                long bnew = b + i;      
                countMoves = i;        
                long cur = a;
                while (cur > 0) {
                    cur /= bnew;
                    countMoves++;
                }
                
                 
                 minMoves=Math.min(minMoves, countMoves);
   
                 
            }
            System.out.println(minMoves);
        }
        
    }
    
}
