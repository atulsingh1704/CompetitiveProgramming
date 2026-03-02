import java.util.*;
public class MilyaandTwoArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            
            List<Integer> a = new ArrayList<>();
            List<Integer> b = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                a.add(sc.nextInt());
            }
            for (int i = 0; i < n; i++) {
                b.add(sc.nextInt());
            }

            Collections.sort(a);
            Collections.sort(b); 
            Set<Integer> distinctSums = new HashSet<>();
            int countDistinct = 0;
           // int lp = 0, rp = n - 1; 
            for(int i=0;i<n;i++)
            {
                for(int j=0;j<n;j++)
                {
                    int sum = a.get(i) + b.get(j);

                if (!distinctSums.contains(sum)) {
                    distinctSums.add(sum);
                    countDistinct++;
                }
                if (countDistinct >= 3) { 
                    break; 
                }
            }
        }
           /*  while (lp < a.size() && rp >= 0 &&a.get(lp)!=-1 &&b.get(rp)!=-1) {
                int sum = a.get(lp) + b.get(rp);

                if (!distinctSums.contains(sum)) {
                    distinctSums.add(sum);
                    countDistinct++;
                   a.set(lp,-1 );
                   b.set(rp,-1);
                   lp++;
                   rp=n-1;
                } else {
                    rp--; 
                }
                if(rp==0)
                {
                    lp++;
                    rp=n-1;
                }
                if (countDistinct >= 3) { 
                    break; 
                }
            
            }*/

            System.out.println(countDistinct >= 3 ? "YES" : "NO");

        

        }
    }
    
}

