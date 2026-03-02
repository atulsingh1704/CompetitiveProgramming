import java.util.*;
public class Fibonaaciness {

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int a1=sc.nextInt();
            int a2=sc.nextInt();
            int a4=sc.nextInt();
            int a5=sc.nextInt();
            int x1=a1+a2;
            int x2=a4-a2;
            int x3=a5-a4;
            
            if(x1==x2 && x2==x3)
            {
                System.out.println(3);
            }
            else if(x2==x3||x1==x2||x1==x3)
            {
               System.out.println(2);
            }
            else
            {
            System.out.println(1);
            }
         

        }
    }
}
