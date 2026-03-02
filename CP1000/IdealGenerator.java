import java.util.*;

public class IdealGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt(); // number of test cases

        while (t-- > 0) {
            int n=sc.nextInt();
           if(n%2==0)
           {
            System.out.println("NO");
               }
               else{
                System.out.println("YES");
               }
        }

        sc.close();
    }
}
