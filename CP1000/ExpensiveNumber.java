import java.math.BigInteger;
import java.util.*;

public class ExpensiveNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt(); // number of test cases

        while (t-- > 0) {
            String s=sc.next();
            int l=s.length()-1;
            int l1=l;
            int countTrailing0=0;
            int countTBetween=-1;
            boolean flag1=false,flag2=false;
            while(l>=0)
            {
                
                if(s.charAt(l)=='0'&&flag1==false)
                {
                    countTrailing0++;
                }
                if(s.charAt(l)!='0')
                {
                    flag1=true;
                    countTBetween++;
                }
               l--;
               
            }
            System.out.println(countTBetween+countTrailing0);
           
           
        }

        sc.close();
    }
}


