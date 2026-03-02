import java.math.BigInteger;
import java.util.Scanner;

public class SimpleRepetition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int x= sc.nextInt();
            int k = sc.nextInt();
            if(x==1&&k==2)
            {
                System.out.println("YES");
            }
            else if(isPrime(x)&&k==1)
            {
                System.out.println("YES");
            }
            else
            {
                System.out.println("NO");
            }
           
        }
        sc.close();
    }
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
