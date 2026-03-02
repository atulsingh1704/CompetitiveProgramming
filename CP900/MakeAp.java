import java.util.*;
public class MakeAp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while (t-->0) {
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();
           /* if((Math.abs(b-a)==0&&Math.abs(c-b)==1)|| (Math.abs(b-a)==1&&Math.abs(c-b)==0)){
                System.out.println("NO");
                continue;
            }*/ 
        
           
            
            if ((2 * b - c) > 0 && (2 * b - c) % a == 0) {
                System.out.println("YES");
            }
           
            else if ((a + c) % (2 * b) == 0) {
                System.out.println("YES");
            }
            
            else if ((2 * b - a) > 0 && (2 * b - a) % c == 0) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        }
    }    
}
