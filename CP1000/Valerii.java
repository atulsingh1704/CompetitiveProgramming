import java.util.*;

public class Valerii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();  // number of test cases

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            Set<Integer> seen = new HashSet<>();
            boolean foundDuplicate = false;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                if (seen.contains(a[i])) {
                    foundDuplicate = true;
                }
                seen.add(a[i]);
            }

            System.out.println(foundDuplicate ? "YES" : "NO");
        }
    }
}
