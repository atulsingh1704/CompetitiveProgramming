import java.math.BigInteger;
import java.util.*;
public class OddDivisor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            long n=sc.nextLong();
            
           boolean flag=false;
                if(n%2==0)
                {
                    while(n>=2){
                        if(n%2==0){
                            n=n/2;
                        }else{
                            System.out.println("YES");
                            flag=true;
                            break;
                        }
                    }
                }
                else{
                    flag=true;
                    System.out.println("YES");
                }
                if(flag==false){
                    System.out.println("NO");
                }
            
        }
    }
}
