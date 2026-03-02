import java.util.Scanner;

public class AvtoBus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt(); 
         while (t-- > 0) {
            long n = sc.nextLong(); 
            if (n % 2 != 0 || n<4) {
                System.out.println(-1);
            } else if(n==4){
                System.out.println(1+" "+1);
            }else {
               if(n%4==0&&n%6==0)
               {
                System.out.println(n/6+" "+n/4);
               }else if(n%4==0&& n%6!=0)
               {
                System.out.println(n/6+1+" "+n/4);
               }
            else if (n%6==0&&n%4!=0)
               {
                System.out.println(n/6+" "+n/4);
               }
               else if(n%4!=0 && n%6!=0){
                System.out.println(n/6+1+" "+n/4);
               }
            }
            }
           
        }
           
        
        
    }


