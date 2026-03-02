import java.util.Scanner;

    public class NITDestroysUniverse {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt(); 
            
            while (t-- > 0) {
                int n = sc.nextInt(); 
                int[] a = new int[n];
                int count[]=new int[n];
                int j=0;
                
                for (int i = 0; i < n; i++) {
                    a[i] = sc.nextInt();
                    if (a[i] != 0) {
                       count[j]++;
                    } else {
                        j++;
                        
                    }
                    
                }
                int frq=0;
                for (int i = 0; i < n; i++)
               {
                if(count[i]>0)
                {
                    frq++;
                }
               }
               if(frq>=2)
               {
                  System.out.println(2);
               }
               else{
                System.out.println(frq);
               }
            }
            sc.close();
        }
    }
    

