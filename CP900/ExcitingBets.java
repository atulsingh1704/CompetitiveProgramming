import java.util.*;
public class ExcitingBets {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            long a=sc.nextLong();
            long b=sc.nextLong();
            if(a==b){
                System.out.println(0+" "+0);
            }else if(Math.abs(a-b)==1)
            {
                System.out.println(1+" "+0);
            }
            else if(a==0||b==0)
            {
                System.out.println(Math.max(a,b)+" "+0);
            }
            else{
                long p=Math.abs(a-b);
                long k1=a%p;
                long k2=p-a%p;
                System.out.println(p+" "+Math.min(k1,k2));
            }
           

        }
    }
    
}
