import java.util.*;
public class BasketballTogether {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
            int n=sc.nextInt();
            int d=sc.nextInt();
            int p[]=new int[n];
            for(int i=0;i<n;i++)
            {
                p[i]=sc.nextInt();
            }
            Arrays.sort(p);
            int playersRemaining=n,teamsCount=0,i=1;
            while(playersRemaining>0&&i<=n)
            {   
                int playersRequired=(int)Math.ceil((double)(d+1)/p[n-i]);
               // System.out.print(playersRequired+" ");
                if(playersRequired<=playersRemaining)
                {
                    teamsCount++;
                    playersRemaining-=playersRequired;
                }
                else
                {
                    break;
                }
                i++;
            }
            System.out.println(teamsCount);
       
    }
    
}
