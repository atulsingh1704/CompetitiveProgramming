import java.util.*;
public class ABBalance {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            String s=sc.next();
            
            
            if(s.charAt(0)==s.charAt(s.length()-1))
            {
                System.out.println(s); 
            }
            else{
                String sMod=s.charAt(s.length()-1)+s.substring(1,s.length());
                System.out.println(sMod);
            }
        }
    }
    
}
