import java.util.*;

public class ArrayMergingSumChains {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            if (n == 0) {
                System.out.println(0);
                continue;
            }

            int[] a = new int[n];
            int[] b = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            for (int i = 0; i < n; i++) b[i] = sc.nextInt();
         Map<Integer, Integer> aMax = computeMaxRuns(a);
        Map<Integer, Integer> bMax = computeMaxRuns(b);
        
        int max = 0;
        for (int x : aMax.keySet()) {
            int sum = aMax.get(x) + bMax.getOrDefault(x, 0);
            if (sum > max) max = sum;
        }
        for (int x : bMax.keySet()) {
            if (!aMax.containsKey(x)) {
                int sum = bMax.get(x);
                if (sum > max) max = sum;
            }
        }
        System.out.println(max);
    }
}
   


private static Map<Integer, Integer> computeMaxRuns(int[] arr) {
    Map<Integer, Integer> maxMap = new HashMap<>();
    if (arr.length == 0) return maxMap;
    int current = arr[0];
    int count = 1;
    for (int i = 1; i < arr.length; i++) {
        if (arr[i] == current) {
            count++;
        } else {
            maxMap.put(current, Math.max(maxMap.getOrDefault(current, 0), count));
            current = arr[i];
            count = 1;
        }
    }
    maxMap.put(current, Math.max(maxMap.getOrDefault(current, 0), count));
    return maxMap;
}
}


