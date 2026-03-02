import java.util.*;

public class ArrayMergingOptimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            if (n == 0) {   // Handle edge case where n = 0
                System.out.println(0);
                continue;
            }
            int[] a = new int[n];
            int[] b = new int[n];

            // Read input arrays
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }
            
            int maxSum = Integer.MIN_VALUE;

            // Use a single map to track max chains from both arrays
            Map<Integer, Integer> maxChainMapA = new HashMap<>();
            Map<Integer, Integer> maxChainMapB = new HashMap<>();

            // Combine chain calculation for both arrays in a single loop
            findMaxChain(a, maxChainMapA);
            findMaxChain(b, maxChainMapB);
            Set<Integer> allKeys = new HashSet<>();
            allKeys.addAll(maxChainMapA.keySet());
            allKeys.addAll(maxChainMapB.keySet());

            // Find the maximum sum of common key chains
            for (int key : allKeys) {
                int sum = maxChainMapA.getOrDefault(key, 0) + maxChainMapB.getOrDefault(key, 0);
                maxSum = Math.max(maxSum, sum);
            }

            System.out.println(maxSum);
        }
        sc.close();
    }

    // Method to calculate max chains and add to map
    private static void findMaxChain(int[] arr, Map<Integer, Integer> maxChainMap) {
        int currentValue = arr[0];
        int currentChain = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == currentValue) {
                currentChain++;
            } else {
                maxChainMap.put(currentValue, Math.max(maxChainMap.getOrDefault(currentValue, 0), currentChain));
                currentValue = arr[i];
                currentChain = 1;
            }
        }

        // Store the last chain length
        maxChainMap.put(currentValue, Math.max(maxChainMap.getOrDefault(currentValue, 0), currentChain));
    
    }
}
