import java.util.*;
public class BlackandWhiteStripe {
    public static void main(String[] args) {
        
    
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0)
    {
        int n=sc.nextInt();
        int k=sc.nextInt();
        String s=sc.next();
        int countBlack=0,max=0;
        for(int i=0;i<k;i++)
        {
            if(s.charAt(i)=='B')
            {
                countBlack++;
            }
        }
        max=countBlack;
        if(max==k)
        {
            System.out.println(0);
            continue;
        }
        boolean flag=false;
        for(int i=k;i<n;i++)
        {
            
            if(s.charAt(i)=='B')
            {
                countBlack++;
            }
            if(s.charAt(i-k)=='B')
            {
                countBlack--;
            }
            max=Math.max(max,countBlack);
           
        }
        
            System.out.println(k-max);
        
    }
}
    
}
