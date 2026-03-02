import java.util.*;

public class OlyaAndGameWithArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] min1 = new int[n];
            int[] min2 = new int[n];

            for (int i = 0; i < n; i++) {
                int m = sc.nextInt();
                int a1 = Integer.MAX_VALUE;
                int a2 = Integer.MAX_VALUE;

                for (int j = 0; j < m; j++) {
                    int val = sc.nextInt();
                    if (val < a1) {
                        a2 = a1;
                        a1 = val;
                    } else if (val < a2) {
                        a2 = val;
                    }
                }
                min1[i] = a1;
                min2[i] = a2;
            }
            int smallestMin1 = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                smallestMin1 = Math.min(smallestMin1, min1[i]);
            }
            long sum = 0;
            for (int i = 0; i < n; i++) {
                sum += min2[i];
            }

           
            int smallestMin2 = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                smallestMin2 = Math.min(smallestMin2, min2[i]);
            }

            
            long result = sum + smallestMin1 - smallestMin2;
            System.out.println(result);
        }

        sc.close();
    }
}
