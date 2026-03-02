import java.util.*;
public class RoofConstruction {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int kBit=(int)(Math.log(n-1)/Math.log(2));
            int end=(int)Math.pow(2, kBit);
           
            for(int i=1;i<end;i++)
            System.out.print(i+" ");
             System.out.print(0+" ");
             for(int i=end;i<n;i++)
             System.out.print(i+" ");
            System.out.println();
            
           
        }
    }
    
}
