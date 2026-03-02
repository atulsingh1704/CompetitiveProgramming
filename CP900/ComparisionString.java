import java.util.*;
public class ComparisionString {
    public static void main(String[] args) {
        
    
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            String s=sc.next();
            int countl=0,countr=0,k=0,k1=0;
            for(int i=0;i<n;i++)
            {
                if(s.charAt(i)=='<')
                {
                    countl++;
                    countr=0;
                }
                else{
                    countl=0;
                    countr++;
                }
               k1= Math.max(countl,countr);
               k=Math.max(k1,k);
            }
            System.out.println(k+1);
           

        }
    }
}
