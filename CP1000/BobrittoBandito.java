import java.util.Scanner;

public class BobrittoBandito {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt(); 
        while(t-->0)
        {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int l = sc.nextInt();
            int r = sc.nextInt();
           
            int l1 = -1*m*(-1*l)/(-1*l+r);
            int r1 = l1+m;
            System.out.println(l1 + " " + r1);
           
            
        }
    }
}
