import java.util.Scanner;
 
public class RedVersusBlue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int r=sc.nextInt();
            int b=sc.nextInt();
            int groupSize=r/(b+1);
            int remainder=r%(b+1);
            
            int count=0;
            for(int i=0;i<b+1;i++)
            {
                 while(count<groupSize &&r>0)
                 {
                    System.out.print('R');
                    r--;
                    count++;
                 }  
                 if(remainder>0)
                 {
                    System.out.print('R');
                    remainder--;
                 }
                 if(i<b)
                 {
                 System.out.print('B');
                 }   
                 count=0;
            }
            
            System.out.println();
 
        }
        sc.close();
    }
}
