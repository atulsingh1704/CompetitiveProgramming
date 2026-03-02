import java.util.*;
public class LongestDivisosInterval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            long n=sc.nextLong();
            int maxcount=0,count=0;
           double k=Math.sqrt(n);
           if(n%2!=0)
           {
            System.out.println(1);
            continue;
           }
           else if(n%3!=0){
            System.out.println(2);
            continue;
        }
        else{
            int i=1;
        while(n%i==0)
        {
            i++;
        }
            System.out.println(i-1);

        }
        }
        
    }
    
}
