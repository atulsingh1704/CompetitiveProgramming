import java.util.*;
public class LukisaFoodie {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int n=sc.nextInt();
            int x=sc.nextInt();
            int arr[]=new int[n];
            int countMoves=0;
            for(int i=0;i<arr.length;i++)
            {
                arr[i]=sc.nextInt();
            }
            int l=arr[0]-x;
            int r=arr[0]+x;
            for(int i=1;i<n;i++)
            {
                l=Math.max(l, arr[i]-x);
                r=Math.min(r, arr[i]+x);
                if(l>r)
                {
                        l=arr[i]-x;
                     r=arr[i]+x;
                    countMoves++;
                } 
                
            }
            System.out.println(countMoves);

            
        }
    }
}
