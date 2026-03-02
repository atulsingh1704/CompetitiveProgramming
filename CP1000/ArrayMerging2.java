import java.io.*;
import java.util.*;

public class ArrayMerging2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder output = new StringBuilder();

        int t = Integer.parseInt(br.readLine());

        int[] countA = new int[400001];
        int[] countB = new int[400001];
        int[] a = new int[200001]; 
        int[] b = new int[200001]; 
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());

            List<Integer> updatedIndices = new ArrayList<>();

            StringTokenizer stA = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(stA.nextToken());
            }

            StringTokenizer stB = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                b[i] = Integer.parseInt(stB.nextToken());
            }

            int counta = 1;
            for (int i = 1; i < n; i++) {
                if (a[i] == a[i - 1]) {
                    counta++;
                } else {
                    int val = a[i - 1];
                    countA[val] = Math.max(countA[val], counta);
                    updatedIndices.add(val);
                    counta = 1;
                }
            }
            int valA = a[n - 1];
            countA[valA] = Math.max(countA[valA], counta);
            updatedIndices.add(valA);

            int countb = 1;
            for (int i = 1; i < n; i++) {
                if (b[i] == b[i - 1]) {
                    countb++;
                } else {
                    int val = b[i - 1];
                    countB[val] = Math.max(countB[val], countb);
                    updatedIndices.add(val);
                    countb = 1;
                }
            }
            int valB = b[n - 1];
            countB[valB] = Math.max(countB[valB], countb);
            updatedIndices.add(valB);

            int max = 0;
            for (int val : updatedIndices) {
                max = Math.max(max, countA[val] + countB[val]);
            }

            
            for (int val : updatedIndices) {
                countA[val] = 0;
                countB[val] = 0; 
            }

            output.append(max).append('\n');
        }

        System.out.print(output);
    }
}
