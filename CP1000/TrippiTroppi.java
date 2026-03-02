import java.util.Scanner;

public class TrippiTroppi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        sc.nextLine(); 

        while (t-- > 0) {
            String[] words = sc.nextLine().split(" ");
           
            String result = "" + words[0].charAt(0) + words[1].charAt(0) + words[2].charAt(0);
            System.out.println(result.toLowerCase());
        }

        sc.close();
    }
}
