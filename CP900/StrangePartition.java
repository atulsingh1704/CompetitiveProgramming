import java.util.*;
public class StrangePartition {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            long x=sc.nextLong();
            long a[]=new long [n];
            int countNormal=0;
            long min=0,max=0,count=0;
            int DivisibleSum=0,countDivisible=0;
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextLong();
                if(a[i]%x!=0)
                {
                    DivisibleSum+=a[i];
                    count++;
                    countDivisible+=a[i]/x;
                }
                else{
                    countNormal+=a[i]/x;
                }
                min=countNormal+(long)Math.ceil(DivisibleSum/x);
                 max=countNormal+countDivisible+count;
                
            }
            System.out.println(min+" "+max);
            
        }
    }
}
