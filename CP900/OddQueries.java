import java.util.*;
public class OddQueries {
    public static String lrk(int l1,int r1,int k1,int n,int psum[])
    {
        int sum1=0;
        if(l1>=2)
        {
            sum1=psum[r1-1]-psum[l1-2];
        }
        else{
            sum1=psum[r1-1]-0;
        }
       
        sum1=psum[n-1]-sum1;
        
       sum1= sum1+(r1-l1+1)*k1%2;
       
       
        if(sum1%2==0)
        {
            return "NO";
        }
        else{
            return "YES";
        }
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int q=sc.nextInt();
            int l[]=new int[q];
            int r[]=new int[q];
            int k[]=new int[q];
            int a[]=new int[n];
            int prefixsum[]=new int[n];
            int sum=0;
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
                a[i]=a[i]%2;
                sum=(sum+a[i])%2;
               prefixsum[i]=sum;
            }
            for(int i=0;i<q;i++)
            {
                l[i]=sc.nextInt();
                r[i]=sc.nextInt();
                k[i]=sc.nextInt();
                
            }
            for(int i=0;i<q;i++)
            {
                System.out.println(OddQueries.lrk(l[i],r[i],k[i],n,prefixsum));
                
            }
        }
    }
}/*import java.util.*;
public class OddQueries {
    public static String lrk(int l1,int r1,int k1,int a1[],int sum)
    {
        int sum1=0;
        for(int i=l1-1;i<r1;i++)
        {
            sum1+=a1[i]%2;
        }
        sum1=sum-sum1+(l1-r1+1)*k1;
        if(sum1%2==0)
        {
            return "NO";
        }
        else{
            return "YES";
        }
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int q=sc.nextInt();
            int l[]=new int[q];
            int r[]=new int[q];
            int k[]=new int[q];
            int a[]=new int[n];
            int sum=0;
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
                sum+=a[i]%2;
            }
            for(int i=0;i<q;i++)
            {
                l[i]=sc.nextInt();
                r[i]=sc.nextInt();
                k[i]=sc.nextInt();
                
            }
            for(int i=0;i<q;i++)
            {
                System.out.println(OddQueries.lrk(l[i],r[i],k[i],a,sum));
                
            }
        }
    }
} */
