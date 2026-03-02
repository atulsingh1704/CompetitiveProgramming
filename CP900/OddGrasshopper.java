import java.util.*;
public class OddGrasshopper {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            long x=sc.nextLong();
            long n=sc.nextLong();
            long k=0;
            if(n%4==1){
                k=k-n;
       
            }
            else if(n%4==2)
            {
            k=k+1;
            }
            else if(n%4==3)
            {
            k=k+1+n;
            }
           if(x%2==0){
            System.out.println(x+k);
           
           }
          else{
             System.out.println(x-k);
            }
           
           }
           
            }
            
        }
    

