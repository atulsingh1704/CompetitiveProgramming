import java.util.*;
public class CodeforcesDiv3r981q2 {
    boolean checkSwap(int i,int a[],int n)
    {//&&a[i]!=a[n-i]&&a[i]!=a[n-i+2]
        if(a[i]!=a[n-i+1])
        {
            
            return true;

        }
        else{
            return false;
        }
        
    }
    boolean checkDisturbance(int countDisturbance,int moves)
    {
        if(countDisturbance==0)
        {
            return true;
        }
        return false;
    }
    void swap(int a[],int i,int n)
    {
        int temp=a[i];
        a[i]=a[n-i+1];
        a[n-i+1]=temp;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int a[]=new int[n+2];
            int countDisturbance=0;
            for(int i=1;i<=n;i++)
            {
                a[i]=sc.nextInt();
                if(a[i]==a[i-1])
                {
                    countDisturbance++;
                }
            }
            int moves=0;
            CodeforcesDiv3r981q2 obj=new CodeforcesDiv3r981q2();
            boolean found=false;
            for(int i=1;i<=n;i++)
            {
                
                if(obj.checkDisturbance(countDisturbance, moves))
                {
                    System.out.println(countDisturbance);
                    found=true;
                    break;
                }
                
                if(obj.checkSwap(i, a, n)){
                    obj.swap(a, i, n);
                    moves++;
                    countDisturbance--;
                }
            }
            if(found==false){
                System.out.println(countDisturbance);
            }
            

           
            

        }
    }
}
