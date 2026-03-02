import java.util.*;
public class CodeforcesDiv3r981q1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int n1=n-n/2;
            int n2=n/2;
            int sum1=n1*(1-2*n1);
            int sum2=n2*(1+2*n2);
           
            if(sum1+sum2<0)
            {
                System.out.println("Kosuke");
            }
            else{
                System.out.println("Sakurako");
            }
        }
    }

}