import java.util.*;
public class G01Game {
    public static int chechkS(String s,int count) 
    {
        for(int i=0;i<s.length()-1;i++)
            {
                 if((s.charAt(i)=='1'&& s.charAt(i+1)=='0')||(s.charAt(i)=='0'&& s.charAt(i+1)=='1'))
                {
                    String s1=s.substring(0, i)+s.substring(i+2);
                    count++;
                    return chechkS(s1, count);
                }
                 
            }
            return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) 
        {
            String s=sc.next();
            int countMoves=0;
        G01Game obj= new G01Game();
        countMoves=  obj.chechkS(s,countMoves);
            
            if(countMoves%2==0)
            {
                System.out.println("NET");
            }
            else{
                System.out.println("DA");
            }
            
        }
    }
    

    
}
