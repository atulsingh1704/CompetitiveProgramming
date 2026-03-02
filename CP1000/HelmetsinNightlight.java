import java.util.*;
public class HelmetsinNightlight {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int p=sc.nextInt();
            int res[]=new int [n];
            int cost[]=new int [n];
            

            List<Map.Entry<Integer,Integer>> list = new ArrayList<>();
            
            for(int i=0;i<n;i++)
            {
                res[i]=sc.nextInt();

            }
             for(int i=0;i<n;i++)
            {
                cost[i]=sc.nextInt();
                if(cost[i]<p)
                list.add(new AbstractMap.SimpleEntry<>(cost[i], res[i]));
            }
            list.sort(Comparator.comparingInt(Map.Entry::getKey));
            long netCost=p;
            n=n-1;
            int i=0;
            while (n > 0 && i < list.size())
             {
                Map.Entry<Integer, Integer> entry = list.get(i);
               
                if(entry.getValue()<n)
                {
                    netCost +=(long)entry.getKey()*entry.getValue();
                    n-=entry.getValue();
                }
                else
                {
                    netCost+=(long)entry.getKey()*n;
                    n=0;
                }
                
                i++;
            }
            if(n!=0)
            {
                netCost+=(long)p*n;
            }
            System.out.println(netCost);
          
        }
    }
   

}
