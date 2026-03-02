import java.util.Scanner;

public class MexorMixUp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int a=sc.nextInt();
            int b=sc.nextInt();
            int count=a;
            int r = (a - 1) & 3; 
            int x0;
            if (r == 0)      x0 = a - 1;
            else if (r == 1) x0 = 1;
            else if (r == 2) x0 = a;
            else             x0 = 0;
            long xExtra = x0 ^ b;
            
            if (xExtra == 0) {
                System.out.println(a);
            } else if (xExtra == a) {
                System.out.println(a + 2);
            } else {
                System.out.println(a + 1);
            }
        }
        sc.close();
    }
}

