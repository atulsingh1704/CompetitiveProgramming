import java.util.*;
public class MakeitEven {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            long n=sc.nextLong();
            int count=0;
            boolean flag=false;
            if(n==1)
            {
                System.out.println(0);
                continue;
            }
          else if(n>=1)
            {
                if(n%3==0)
                {
                    while(n%3==0)
                    {
                        if(n%6==0)
                        {
                            n=n/6;
                            count++;
                        }else{
                            n=n*2;
                            n=n/6;
                            count+=2;
                        }
                    }
                }  
                else{
                    System.out.println(-1);
                    continue;
                    
                }
               
            }
            if(n==1)
            {
                System.out.println(count);
            }
            else{
                System.out.println(-1);
            }
        }
    }
}
    

