import java.util.*;
import java.lang.*;
 class Main 
 {
    public static void main(String[] args) throws java.lang.Exception{
     Scanner sc=new Scanner(System.in);
         int t=sc.nextInt();
         while(t-->0)
         {
            int n=sc.nextInt();
            int c=sc.nextInt();
            int cows[]=new int[n];
            for(int i=0;i<n;i++)
            {
                cows[i]=sc.nextInt();
            }
            Arrays.sort(cows);
            int left=cows[0];
            int right=cows[n-1]-cows[0];
            int result=-1;
            while(left<=right)
            {
                int mid=left+(right-left)/2;
                if(isPossible(cows,mid,c))
                {
                   left=mid+1;
                   result=mid;
                }
                else
                {
                    right=mid-1;
                }
            }
            System.out.println(result);
         }
         sc.close();
        }
        public static boolean isPossible(int []cows,int mid,int c)
        {
            int count=1;
            int lastPosition=cows[0];
            for(int i=1;i<cows.length;i++)
            {
                if(cows[i]-lastPosition>=mid)
                {
                    count++;
                    lastPosition=cows[i];
                    if(count==c)
                    {return true;}
                }
                
            }
            return false;
        }
        
    
}
    
    

