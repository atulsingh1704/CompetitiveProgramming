import java.util.*;

public class BrrBrrrPatapim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            int[][] G = new int[n+1][n+1];
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    G[i][j] = sc.nextInt();
                }
            }
            boolean a[]=new boolean[2*n+1];
            int c=-1;
            for(int i=1;i<=n;i++)
            {
                for(int j=1;j<=n;j++)
                {
                    a[G[i][j]]=true;
                    
                }
            }
            int a1=-1;
            for(int i=1;i<=2*n;i++)
            {
                if(a[i]==false)
                {
                    a1=i;
                }
            }
            LinkedHashSet<Integer> abc = new LinkedHashSet<>();
            abc.add(a1);
            for(int i=1;i<=n;i++)
            {
                for(int j=1;j<=n;j++)
                {
                   abc.add(G[i][j]);
                }
            }
            for (Integer x :abc) {
                System.out.print(x+" ");
                
            }
            System.out.println();
            
       
    }
}
}
