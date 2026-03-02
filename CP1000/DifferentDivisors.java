import java.util.*;

public class DifferentDivisors {

    static final int MAX = 200000;
    static boolean[] isPrime = new boolean[MAX];

    // Sieve of Eratosthenes
    static void sieve() {
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i < MAX; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < MAX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

   
    static int nextPrime(int x) {
        while (!isPrime[x]) x++;
        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sieve();

        int t = sc.nextInt();
        while (t-- > 0) {
            int d = sc.nextInt();
            int p1 = nextPrime(1 + d);
            int p2 = nextPrime(p1 + d);
            int a = p1 * p2;
            System.out.println(a);
        }
    }
}
