import java.util.*;
import java.util.stream.Collectors;

public class Monsters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int a[] = new int[n];
            Map<Integer, Integer> map = new HashMap<>();

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                
                a[i] = (a[i] - 1) % k;
                map.put(i + 1, a[i]);
            }

           
            Map<Integer, Integer> sortedMap = map.entrySet()
                .stream()
                .sorted((e1, e2) -> {
                    int cmp = Integer.compare(e2.getValue(), e1.getValue());
                    if (cmp == 0) {
                        return Integer.compare(e1.getKey(), e2.getKey());
                    }
                    return cmp;
                })
                .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    Map.Entry::getValue,
                    (e1, e2) -> e1,
                    LinkedHashMap::new
                ));

            sortedMap.keySet().forEach(key -> System.out.print(key + " "));
            System.out.println();
        }
        sc.close();
    }
}
