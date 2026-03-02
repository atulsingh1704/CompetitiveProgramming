import java.util.*;
public class YogurtSale {



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int a=sc.nextInt();
            int b=sc.nextInt();
            if(a<=b-a)
            {
                System.out.println(n*a);
            }
            else
            {
                if(n%2==0)
                {
                    System.out.println((n*b)/2);
                }
                else{
                    System.out.println((n/2)*b+a);
                }

            }
        }
    }
}
