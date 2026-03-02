import java.util.*;
public class NumbersBox {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0)
    {
        int n=sc.nextInt();
        int m=sc.nextInt();
        int nums[][]=new int [n][m];
        int gnn=Integer.MAX_VALUE;
        int countNegative=0;
        int sum=0;
        boolean flag=false;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                nums[i][j]=sc.nextInt();
                 gnn=Math.min(Math.abs(nums[i][j]),gnn);
                if(nums[i][j]<0)
                {
                    countNegative++;
                   

                }
                if (nums[i][j]==0) {
                    flag=true;
                }
                sum+=Math.abs(nums[i][j]);
            }
            
        }
        if(flag==true)
        {
            System.out.println(sum);
            continue;
        }
        if (countNegative%2==0)
        {
            System.out.println(sum);
        }

        else{
            System.out.println(sum-2*gnn);
        }
         
    }
}
    
}
