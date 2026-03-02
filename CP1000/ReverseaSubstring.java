import java.util.*;
public class ReverseaSubstring {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        
            int len=sc.nextInt();
            String s=sc.next();
            boolean flag=false;
            for(int i=0;i<len-1;i++)
            {
                if(s.charAt(i)>s.charAt(i+1))
                {
                    System.out.println("YES");
                    int sol=i+1;
                    System.out.println(sol+" "+(sol+1));
                    flag=true;
                    break;
                }
            }
            if(flag==false)
            {
                System.out.println("NO");
            }
            
        
        
    }
    
}
