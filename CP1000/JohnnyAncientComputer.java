import java.util.Scanner;

public class JohnnyAncientComputer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); 

        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();

            long min = Math.min(a, b);
            long max = Math.max(a, b);

            if (max % min != 0) {
                System.out.println(-1);
                continue;
            }

            long ratio = max / min;

            
            int ops = 0;
            while (ratio % 8 == 0) {
                ratio /= 8;
                ops++;
            }
            while (ratio % 4 == 0) {
                ratio /= 4;
                ops++;
            }
            while (ratio % 2 == 0) {
                ratio /= 2;
                ops++;
            }

            if (ratio != 1) {
                System.out.println(-1);
            } else {
                System.out.println(ops);
            }
        }

        sc.close();
    }
}
