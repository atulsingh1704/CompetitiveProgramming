import java.util.*;

public class FairNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long n = sc.nextLong();
            while (!isFair(n)) {
                n++;
            }
            System.out.println(n);
        }
    }

    static boolean isFair(long n) {
        long original = n;
        while (n > 0) {
            long digit = n % 10;
            if (digit != 0 && original % digit != 0) {
                return false;
            }
            n /= 10;
        }
        return true;
    }
}
