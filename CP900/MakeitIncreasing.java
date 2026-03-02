import java.util.*;
public class MakeitIncreasing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int n=sc.nextInt();
            boolean flag=true;
            long a[]=new long[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            if(n==1){
                System.out.println(0);
                continue;
            }
            int countmoves=0,count1=0;
            for(int i=n-1;i>=1;i--){
                if(a[i]==1){
                    count1++;
                }
                if(count1==2 ||a[i]==0){
                    System.out.println(-1);
                    flag=false;
                    break;
                }
                while(a[i]<=a[i-1] && a[i]!=0){
                    
                    a[i-1]=a[i-1]/2;
                    countmoves++;
                }
            }
            if(flag==true){
                System.out.println(countmoves);
            }
            
        }
    }
    
}
